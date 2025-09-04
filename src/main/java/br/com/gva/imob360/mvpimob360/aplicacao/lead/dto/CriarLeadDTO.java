package br.com.gva.imob360.mvpimob360.aplicacao.lead.dto;

import lombok.Getter;

import java.util.UUID;

@Getter
public class CriarLeadDTO {
    private UUID imovelId;
    private String nome;
    private String email;
    private String telefone;
    private String mensagem;
}
