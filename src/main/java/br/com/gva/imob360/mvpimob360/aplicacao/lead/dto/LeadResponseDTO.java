package br.com.gva.imob360.mvpimob360.aplicacao.lead.dto;

import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class LeadResponseDTO {
    private final UUID id;
    private final UUID imovelId;
    private final String nome;
    private final String email;
    private final String telefone;
    private final String mensagem;
    private final LocalDateTime dataCriacao;

    public LeadResponseDTO(Lead lead) {
        this.id = lead.getId();
        this.imovelId = lead.getImovelId();
        this.nome = lead.getNome();
        this.email = lead.getEmail();
        this.telefone = lead.getTelefone();
        this.mensagem = lead.getMensagem();
        this.dataCriacao = lead.getDataCriacao();
    }
}
