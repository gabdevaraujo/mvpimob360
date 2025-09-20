package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.lead.repositorio;

import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;
import br.com.gva.imob360.mvpimob360.dominio.lead.repositorio.LeadRepository;
import br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.lead.entidade.LeadJpa;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class LeadRepositoryImpl implements LeadRepository {

    private final LeadSpringDataRepository repository;

    @Override
    public Lead salvar(Lead lead) {
        LeadJpa leadJpa = LeadJpa.fromDomain(lead);
        LeadJpa leadSalvo = repository.save(leadJpa);
        return leadSalvo.toDomain();
    }

    @Override
    public Page<Lead> buscarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(LeadJpa::toDomain);
    }
}
