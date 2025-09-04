package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.repositorio;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.entidade.ImovelJpa;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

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
    public List<Imovel> buscarTodos() {
        return repository.findAll().stream()
                .map(ImovelJpa::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deletar(Long id) {
        repository.findByIdAmigavel(id).ifPresent(repository::delete);
    }

    @Override
    public List<Imovel> buscarPorFiltro(ImovelFiltroDTO filtro) {
        return repository.findAll(imovelSpecification.comFiltro(filtro)).stream()
                .map(ImovelJpa::toDomain)
                .collect(Collectors.toList());
    }
}
