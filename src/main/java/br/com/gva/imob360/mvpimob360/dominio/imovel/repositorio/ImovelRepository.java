package br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * A interface do repositório define o contrato que a camada de domínio
 * espera para a persistência de agregados Imovel.
 * A implementação real será feita na camada de infraestrutura.
 */
public interface ImovelRepository {

    /**
     * Salva um agregado Imovel (seja novo ou uma atualização).
     * @param imovel O agregado a ser salvo.
     * @return O agregado salvo, possivelmente com informações atualizadas (como IDs).
     */
    Imovel salvar(Imovel imovel);

    /**
     * Busca um Imovel pelo seu identificador único (UUID).
     * @param id O UUID do imóvel.
     * @return um Optional contendo o Imovel se encontrado, ou vazio caso contrário.
     */
    Optional<Imovel> buscarPorId(UUID id);

    /**
     * Busca um Imovel pelo seu código de referência.
     * @param codigoReferencia O código de referência do imóvel.
     * @return um Optional contendo o Imovel se encontrado, ou vazio caso contrário.
     */
    Optional<Imovel> buscarPorCodigoReferencia(String codigoReferencia);

    /**
     * Busca um Imovel pelo seu ID amigável.
     * @param idAmigavel O ID amigável do imóvel.
     * @return um Optional contendo o Imovel se encontrado, ou vazio caso contrário.
     */
    Optional<Imovel> buscarPorIdAmigavel(Long idAmigavel);

    /**
     * Retorna uma lista de todos os imóveis.
     * Em uma aplicação real, isso deveria incluir paginação.
     * @return uma lista de Imoveis.
     */
    List<Imovel> buscarTodos();

    /**
     * Deleta um Imovel pelo seu ID.
     * @param id O ID do imóvel a ser deletado.
     */
    void deletar(Long id);

    List<Imovel> buscarPorFiltro(ImovelFiltroDTO filtro);

}
