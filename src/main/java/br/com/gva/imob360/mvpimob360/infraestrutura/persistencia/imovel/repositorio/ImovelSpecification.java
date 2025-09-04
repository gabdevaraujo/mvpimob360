package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.repositorio;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.entidade.ImovelJpa;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ImovelSpecification {

    public Specification<ImovelJpa> comFiltro(ImovelFiltroDTO filtro) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filtro.getTipo() != null) {
                predicates.add(criteriaBuilder.equal(root.get("tipo"), filtro.getTipo()));
            }

            if (filtro.getCidade() != null && !filtro.getCidade().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("endereco").get("cidade")),
                        "%" + filtro.getCidade().toLowerCase() + "%"));
            }

            if (filtro.getBairro() != null && !filtro.getBairro().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("endereco").get("bairro")),
                        "%" + filtro.getBairro().toLowerCase() + "%"));
            }

            if (filtro.getStatus() != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), filtro.getStatus()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
