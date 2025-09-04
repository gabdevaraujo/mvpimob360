package br.com.gva.imob360.mvpimob360.dominio.lead.agregado;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class Lead {

    private final UUID id;
    private final UUID imovelId;
    private final String nome;
    private final String email;
    private final String telefone;
    private final String mensagem;
    private final LocalDateTime dataCriacao;

    @Builder
    public Lead(UUID imovelId, String nome, String email, String telefone, String mensagem) {
        this.id = UUID.randomUUID();
        this.imovelId = imovelId;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.mensagem = mensagem;
        this.dataCriacao = LocalDateTime.now();
    }
}
