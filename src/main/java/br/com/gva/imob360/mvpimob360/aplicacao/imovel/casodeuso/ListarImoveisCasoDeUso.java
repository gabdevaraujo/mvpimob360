package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ListarImoveisCasoDeUso {

    private final ImovelRepository imovelRepository;

    @Transactional(readOnly = true)
    public List<ImovelResponseDTO> executar(ImovelFiltroDTO filtro) {
        return imovelRepository.buscarPorFiltro(filtro)
                .stream()
                .map(ImovelResponseDTO::new)
                .collect(Collectors.toList());
    }
}
