package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.lead.repositorio;

import br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.lead.entidade.LeadJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LeadSpringDataRepository extends JpaRepository<LeadJpa, UUID> {
}
