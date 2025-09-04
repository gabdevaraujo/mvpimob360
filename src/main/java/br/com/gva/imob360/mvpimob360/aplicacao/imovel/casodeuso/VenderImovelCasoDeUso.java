package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class VenderImovelCasoDeUso {

    private final ImovelRepository imovelRepository;

    @Transactional
    public ImovelResponseDTO executar(Long idAmigavel) {
        Imovel imovel = imovelRepository.buscarPorIdAmigavel(idAmigavel)
                .orElseThrow(() -> new ImovelNaoEncontradoException(idAmigavel));

        imovel.vender();

        Imovel imovelVendido = imovelRepository.salvar(imovel);

        return new ImovelResponseDTO(imovelVendido);
    }
}
