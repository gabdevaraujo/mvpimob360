package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class ListarImoveisCasoDeUso {

    private final ImovelRepository imovelRepository;

    @Transactional(readOnly = true)
    public Page<ImovelResponseDTO> executar(ImovelFiltroDTO filtro, Pageable pageable) {
        return imovelRepository.buscarPorFiltro(filtro, pageable)
                .map(ImovelResponseDTO::new);
    }
}
