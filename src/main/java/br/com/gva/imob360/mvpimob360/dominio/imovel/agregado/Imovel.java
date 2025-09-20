package br.com.gva.imob360.mvpimob360.dominio.imovel.agregado;

import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.StatusImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Endereco;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Preco;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
public class Imovel {

    private UUID id;
    private Long idAmigavel;
    private String codigoReferencia;
    private TipoImovel tipo;
    private Endereco endereco;
    private Preco preco;
    private StatusImovel status;
    private String descricao;
    private Integer dormitorios;
    private Integer suites;
    private Integer banheiros;
    private Integer vagasGaragem;
    private BigDecimal area;
    private List<String> caracteristicas;
    private List<String> fotos;
    private final LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    @Builder
    private Imovel(String codigoReferencia, TipoImovel tipo, Endereco endereco, Preco preco, String descricao, Integer dormitorios, Integer suites, Integer banheiros, Integer vagasGaragem, BigDecimal area, List<String> caracteristicas, List<String> fotos) {
        this.codigoReferencia = codigoReferencia;
        this.tipo = tipo;
        this.endereco = endereco;
        this.preco = preco;
        this.descricao = descricao;
        this.dormitorios = dormitorios;
        this.suites = suites;
        this.banheiros = banheiros;
        this.vagasGaragem = vagasGaragem;
        this.area = area;
        this.caracteristicas = caracteristicas;
        this.fotos = fotos;
        this.status = StatusImovel.DESATIVADO; // Um imóvel sempre começa como desativado/rascunho
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void setId(UUID id) {
        if (this.id != null) {
            throw new IllegalStateException("O ID já foi definido e não pode ser alterado.");
        }
        this.id = id;
    }

    public void setIdAmigavel(Long idAmigavel) {
        if (this.idAmigavel != null) {
            throw new IllegalStateException("O ID Amigável já foi definido e não pode ser alterado.");
        }
        this.idAmigavel = idAmigavel;
    }

    // NOVO MÉTODO DE ATUALIZAÇÃO
    public void atualizarDados(String codigoReferencia, TipoImovel tipo, Endereco endereco, Preco preco,
                               String descricao, Integer dormitorios, Integer suites, Integer banheiros, Integer vagasGaragem, BigDecimal area,
                               List<String> caracteristicas, List<String> fotos) {
        this.codigoReferencia = codigoReferencia;
        this.tipo = tipo;
        this.endereco = endereco;
        this.preco = preco;
        this.descricao = descricao;
        this.dormitorios = dormitorios;
        this.suites = suites;
        this.banheiros = banheiros;
        this.vagasGaragem = vagasGaragem;
        this.area = area;
        this.caracteristicas = caracteristicas;
        this.fotos = fotos;
        this.dataAtualizacao = LocalDateTime.now(); // Atualiza a data de modificação
    }

    // Métodos que guardam as regras de negócio
    public void publicar() {
        if (this.preco == null || this.endereco == null) {
            throw new IllegalStateException("Um imóvel precisa de preço e endereço para ser publicado.");
        }
        this.status = StatusImovel.DISPONIVEL;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void desativar() {
        this.status = StatusImovel.DESATIVADO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void vender() {
        if (this.status != StatusImovel.DISPONIVEL && this.status != StatusImovel.EM_NEGOCIACAO) {
            throw new IllegalStateException("Apenas imóveis disponíveis ou em negociação podem ser vendidos.");
        }
        this.status = StatusImovel.VENDIDO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void alterarPreco(Preco novoPreco) {
        if (novoPreco == null) {
            throw new IllegalArgumentException("O novo preço não pode ser nulo.");
        }
        this.preco = novoPreco;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
