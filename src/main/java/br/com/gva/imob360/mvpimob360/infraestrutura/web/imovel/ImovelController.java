package br.com.gva.imob360.mvpimob360.infraestrutura.web.imovel;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.AtualizarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.BuscarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.CriarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.DeletarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.ListarImoveisCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.AtualizarImovelDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.CriarImovelDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/imoveis")
@AllArgsConstructor
public class ImovelController {

    private final CriarImovelCasoDeUso criarImovelCasoDeUso;
    private final BuscarImovelCasoDeUso buscarImovelCasoDeUso;
    private final ListarImoveisCasoDeUso listarImoveisCasoDeUso;
    private final AtualizarImovelCasoDeUso atualizarImovelCasoDeUso;
    private final DeletarImovelCasoDeUso deletarImovelCasoDeUso;

    @PostMapping
    public ResponseEntity<ImovelResponseDTO> criarImovel(@RequestBody CriarImovelDTO criarImovelDTO) {
        ImovelResponseDTO imovelCriado = criarImovelCasoDeUso.executar(criarImovelDTO);
        
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{idAmigavel}")
                .buildAndExpand(imovelCriado.getIdAmigavel())
                .toUri();
        
        return ResponseEntity.created(location).body(imovelCriado);
    }

    @GetMapping("/{idAmigavel}")
    public ResponseEntity<ImovelResponseDTO> buscarImovelPorIdAmigavel(@PathVariable Long idAmigavel) {
        ImovelResponseDTO imovelEncontrado = buscarImovelCasoDeUso.executar(idAmigavel);
        return ResponseEntity.ok(imovelEncontrado);
    }

    @GetMapping
    public ResponseEntity<List<ImovelResponseDTO>> listarImoveis() {
        List<ImovelResponseDTO> imoveis = listarImoveisCasoDeUso.executar();
        return ResponseEntity.ok(imoveis);
    }

    @PutMapping("/{idAmigavel}")
    public ResponseEntity<ImovelResponseDTO> atualizarImovel(@PathVariable Long idAmigavel, @RequestBody AtualizarImovelDTO dto) {
        ImovelResponseDTO imovelAtualizado = atualizarImovelCasoDeUso.executar(idAmigavel, dto);
        return ResponseEntity.ok(imovelAtualizado);
    }

    @DeleteMapping("/{idAmigavel}")
    public ResponseEntity<Void> deletarImovel(@PathVariable Long idAmigavel) {
        deletarImovelCasoDeUso.executar(idAmigavel);
        return ResponseEntity.noContent().build();
    }
}
