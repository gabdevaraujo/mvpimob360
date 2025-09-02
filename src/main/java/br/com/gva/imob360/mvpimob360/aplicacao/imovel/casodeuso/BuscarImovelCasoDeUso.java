package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class BuscarImovelCasoDeUso {

    private final ImovelRepository imovelRepository;

    @Transactional(readOnly = true)
    public ImovelResponseDTO executar(Long idAmigavel) {
        return imovelRepository.buscarPorIdAmigavel(idAmigavel)
                .map(ImovelResponseDTO::new)
                .orElseThrow(() -> new ImovelNaoEncontradoException(idAmigavel));
    }
}
