package br.com.gva.imob360.mvpimob360.infraestrutura.web.imovel;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.*;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.AtualizarImovelDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.CriarImovelDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.StatusImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/v1/imoveis")
@AllArgsConstructor
public class ImovelController {

    private final CriarImovelCasoDeUso criarImovelCasoDeUso;
    private final BuscarImovelCasoDeUso buscarImovelCasoDeUso;
    private final ListarImoveisCasoDeUso listarImoveisCasoDeUso;
    private final AtualizarImovelCasoDeUso atualizarImovelCasoDeUso;
    private final DeletarImovelCasoDeUso deletarImovelCasoDeUso;
    private final PublicarImovelCasoDeUso publicarImovelCasoDeUso;
    private final DesativarImovelCasoDeUso desativarImovelCasoDeUso;
    private final VenderImovelCasoDeUso venderImovelCasoDeUso;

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
    public ResponseEntity<Page<ImovelResponseDTO>> listarImoveis(
            @RequestParam(required = false) TipoImovel tipo,
            @RequestParam(required = false) String cidade,
            @RequestParam(required = false) String bairro,
            @RequestParam(required = false) StatusImovel status,
            Pageable pageable) {

        ImovelFiltroDTO filtro = ImovelFiltroDTO.builder()
                .tipo(tipo)
                .cidade(cidade)
                .bairro(bairro)
                .status(status)
                .build();

        Page<ImovelResponseDTO> imoveis = listarImoveisCasoDeUso.executar(filtro, pageable);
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

    @PostMapping("/{idAmigavel}/publicar")
    public ResponseEntity<ImovelResponseDTO> publicarImovel(@PathVariable Long idAmigavel) {
        ImovelResponseDTO imovelPublicado = publicarImovelCasoDeUso.executar(idAmigavel);
        return ResponseEntity.ok(imovelPublicado);
    }

    @PostMapping("/{idAmigavel}/desativar")
    public ResponseEntity<ImovelResponseDTO> desativarImovel(@PathVariable Long idAmigavel) {
        ImovelResponseDTO imovelDesativado = desativarImovelCasoDeUso.executar(idAmigavel);
        return ResponseEntity.ok(imovelDesativado);
    }

    @PostMapping("/{idAmigavel}/vender")
    public ResponseEntity<ImovelResponseDTO> venderImovel(@PathVariable Long idAmigavel) {
        ImovelResponseDTO imovelVendido = venderImovelCasoDeUso.executar(idAmigavel);
        return ResponseEntity.ok(imovelVendido);
    }
}
