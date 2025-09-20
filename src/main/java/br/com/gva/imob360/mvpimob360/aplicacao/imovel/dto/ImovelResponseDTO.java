package br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto;

import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.StatusImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor
public class ImovelResponseDTO {
    private UUID id;
    private Long idAmigavel;
    private String codigoReferencia;
    private TipoImovel tipo;
    private BigDecimal preco;
    private StatusImovel status;
    private String descricao;
    private Integer dormitorios;
    private Integer suites;
    private Integer banheiros;
    private Integer vagasGaragem;
    private BigDecimal area;
    private List<String> caracteristicas;
    private List<String> fotos;
    private String enderecoCompleto;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    public ImovelResponseDTO(Imovel imovel) {
        this.id = imovel.getId();
        this.idAmigavel = imovel.getIdAmigavel();
        this.codigoReferencia = imovel.getCodigoReferencia();
        this.tipo = imovel.getTipo();
        this.preco = imovel.getPreco() != null ? imovel.getPreco().getValor() : null;
        this.status = imovel.getStatus();
        this.descricao = imovel.getDescricao();
        this.dormitorios = imovel.getDormitorios();
        this.suites = imovel.getSuites();
        this.banheiros = imovel.getBanheiros();
        this.vagasGaragem = imovel.getVagasGaragem();
        this.area = imovel.getArea();
        this.caracteristicas = imovel.getCaracteristicas();
        this.fotos = imovel.getFotos();
        this.enderecoCompleto = imovel.getEndereco() != null ? imovel.getEndereco().toString() : null;
        this.dataCriacao = imovel.getDataCriacao();
        this.dataAtualizacao = imovel.getDataAtualizacao();
    }
}
