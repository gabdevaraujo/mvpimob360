package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.repositorio;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.entidade.ImovelJpa;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@AllArgsConstructor
public class ImovelRepositoryImpl implements ImovelRepository {

    private final ImovelSpringDataRepository repository;
    private final ImovelSpecification imovelSpecification;

    @Override
    public Imovel salvar(Imovel imovel) {

        // Se o imóvel é novo (não tem UUID), busca e atribui o próximo ID amigável
        if (imovel.getId() == null) {
            Long nextIdAmigavel = repository.getNextIdAmigavel();
            imovel.setIdAmigavel(nextIdAmigavel);
        }

        ImovelJpa imovelJpa = ImovelJpa.fromDomain(imovel);
        ImovelJpa imovelSalvo = repository.save(imovelJpa);
        return imovelSalvo.toDomain();
    }

    @Override
    public Optional<Imovel> buscarPorId(UUID id) {
        return repository.findById(id).map(ImovelJpa::toDomain);
    }

    @Override
    public Optional<Imovel> buscarPorCodigoReferencia(String codigoReferencia) {
        return repository.findByCodigoReferencia(codigoReferencia).map(ImovelJpa::toDomain);
    }

    @Override
    public Optional<Imovel> buscarPorIdAmigavel(Long idAmigavel) {
        return repository.findByIdAmigavel(idAmigavel).map(ImovelJpa::toDomain);
    }

    @Override
    public void deletar(Long id) {
        repository.findByIdAmigavel(id).ifPresent(repository::delete);
    }

    @Override
    public Page<Imovel> buscarPorFiltro(ImovelFiltroDTO filtro, Pageable pageable) {
        return repository.findAll(imovelSpecification.comFiltro(filtro), pageable)
                .map(ImovelJpa::toDomain);
    }
}
