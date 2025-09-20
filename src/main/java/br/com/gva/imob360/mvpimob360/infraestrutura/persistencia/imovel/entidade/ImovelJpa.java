package br.com.gva.imob360.mvpimob360.infraestrutura.persistencia.imovel.entidade;

import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.StatusImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Endereco;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Preco;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "imoveis")
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ImovelJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "id_amigavel", unique = true, nullable = false)
    private Long idAmigavel;

    private String codigoReferencia;

    @Enumerated(EnumType.STRING)
    private TipoImovel tipo;

    @Embedded
    private Endereco endereco;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "preco"))
    private Preco preco;

    @Enumerated(EnumType.STRING)
    private StatusImovel status;

    @Lob
    private String descricao;

    private Integer dormitorios;
    private Integer suites;
    private Integer banheiros;
    @Column(name = "vagas_garagem")
    private Integer vagasGaragem;
    private BigDecimal area;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "imovel_caracteristicas", joinColumns = @JoinColumn(name = "imovel_id"))
    @Column(name = "caracteristica")
    private List<String> caracteristicas;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "imovel_fotos", joinColumns = @JoinColumn(name = "imovel_id"))
    @Column(name = "foto_url")
    private List<String> fotos;

    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    // Mapeador: De Domínio para JPA
    public static ImovelJpa fromDomain(Imovel imovel) {
        return ImovelJpa.builder()
                .id(imovel.getId()) // Garante que o ID seja preservado em atualizações
                .idAmigavel(imovel.getIdAmigavel())
                .codigoReferencia(imovel.getCodigoReferencia())
                .tipo(imovel.getTipo())
                .endereco(imovel.getEndereco())
                .preco(imovel.getPreco())
                .status(imovel.getStatus())
                .descricao(imovel.getDescricao())
                .dormitorios(imovel.getDormitorios())
                .suites(imovel.getSuites())
                .banheiros(imovel.getBanheiros())
                .vagasGaragem(imovel.getVagasGaragem())
                .area(imovel.getArea())
                .caracteristicas(imovel.getCaracteristicas())
                .fotos(imovel.getFotos())
                .dataCriacao(imovel.getDataCriacao())
                .dataAtualizacao(imovel.getDataAtualizacao())
                .build();
    }

    // Mapeador: De JPA para Domínio
    public Imovel toDomain() {
        Imovel imovel = Imovel.builder()
                .codigoReferencia(this.codigoReferencia)
                .tipo(this.tipo)
                .endereco(this.endereco)
                .preco(this.preco)
                .descricao(this.descricao)
                .dormitorios(this.dormitorios)
                .suites(this.suites)
                .banheiros(this.banheiros)
                .vagasGaragem(this.vagasGaragem)
                .area(this.area)
                .caracteristicas(this.caracteristicas)
                .fotos(this.fotos)
                .build();
        imovel.setId(this.id);
        imovel.setIdAmigavel(this.idAmigavel);
        return imovel;
    }
}
