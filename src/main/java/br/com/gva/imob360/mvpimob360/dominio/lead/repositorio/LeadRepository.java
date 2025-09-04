package br.com.gva.imob360.mvpimob360.dominio.lead.repositorio;

import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;

public interface LeadRepository {
    Lead salvar(Lead lead);
}
