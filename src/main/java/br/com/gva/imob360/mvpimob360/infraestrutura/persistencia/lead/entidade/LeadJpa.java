package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.lead.entidade;

import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "leads")
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LeadJpa {

    @Id
    private UUID id;
    private UUID imovelId;
    private String nome;
    private String email;
    private String telefone;
    private String mensagem;
    private LocalDateTime dataCriacao;

    public static LeadJpa fromDomain(Lead lead) {
        return LeadJpa.builder()
                .id(lead.getId())
                .imovelId(lead.getImovelId())
                .nome(lead.getNome())
                .email(lead.getEmail())
                .telefone(lead.getTelefone())
                .mensagem(lead.getMensagem())
                .dataCriacao(lead.getDataCriacao())
                .build();
    }

    public Lead toDomain() {
        return Lead.builder()
                .imovelId(this.imovelId)
                .nome(this.nome)
                .email(this.email)
                .telefone(this.telefone)
                .mensagem(this.mensagem)
                .build();
    }
}
