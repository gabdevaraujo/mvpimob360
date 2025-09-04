package br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto;

import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.StatusImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ImovelFiltroDTO {
    private TipoImovel tipo;
    private String cidade;
    private String bairro;
    private StatusImovel status;
}
