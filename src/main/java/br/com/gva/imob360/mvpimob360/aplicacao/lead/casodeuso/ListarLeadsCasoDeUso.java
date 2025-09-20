package br.com.gva.imob360.mvpimob360.aplicacao.lead.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.LeadResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.lead.repositorio.LeadRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class ListarLeadsCasoDeUso {

    private final LeadRepository leadRepository;

    @Transactional(readOnly = true)
    public Page<LeadResponseDTO> executar(Pageable pageable) {
        return leadRepository.buscarTodos(pageable)
                .map(LeadResponseDTO::new);
    }
}
