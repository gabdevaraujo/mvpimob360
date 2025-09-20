package br.com.gva.imob360.mvpimob360.dominio.lead.repositorio;

import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LeadRepository {
    Lead salvar(Lead lead);

    Page<Lead> buscarTodos(Pageable pageable);
}
