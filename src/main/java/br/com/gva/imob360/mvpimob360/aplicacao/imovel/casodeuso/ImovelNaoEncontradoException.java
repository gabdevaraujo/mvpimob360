package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import java.util.UUID;

public class ImovelNaoEncontradoException extends RuntimeException {
    public ImovelNaoEncontradoException(UUID id) {
        super("Imóvel não encontrado com o ID: " + id);
    }

    public ImovelNaoEncontradoException(Long idAmigavel) {
        super("Imóvel não encontrado com o ID: " + idAmigavel);
    }
}
