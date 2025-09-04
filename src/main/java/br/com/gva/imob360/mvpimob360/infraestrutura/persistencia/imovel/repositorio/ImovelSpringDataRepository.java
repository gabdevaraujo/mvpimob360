package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.repositorio;

import br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.entidade.ImovelJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ImovelSpringDataRepository extends JpaRepository<ImovelJpa, UUID>, JpaSpecificationExecutor<ImovelJpa> {
    
    @Query(value = "SELECT nextval('imovel_id_amigavel_seq')", nativeQuery = true)
    Long getNextIdAmigavel();

    // O Spring Data JPA criará a implementação desta query automaticamente
    // com base no nome do método.
    Optional<ImovelJpa> findByCodigoReferencia(String codigoReferencia);
    Optional<ImovelJpa> findByIdAmigavel(Long idAmigavel);
}
