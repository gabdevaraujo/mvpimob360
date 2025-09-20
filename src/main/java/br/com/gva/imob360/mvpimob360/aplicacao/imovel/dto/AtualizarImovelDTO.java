package br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto;

import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Builder
public class AtualizarImovelDTO {
    private String codigoReferencia;
    private TipoImovel tipo;
    private BigDecimal preco;
    private String descricao;
    private Integer dormitorios;
    private Integer suites;
    private Integer banheiros;
    private Integer vagasGaragem;
    private BigDecimal area;
    private List<String> caracteristicas;
    private List<String> fotos;

    // Endereço
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
}
