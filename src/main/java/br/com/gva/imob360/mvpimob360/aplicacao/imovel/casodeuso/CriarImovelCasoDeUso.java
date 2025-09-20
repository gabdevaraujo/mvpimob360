package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.CriarImovelDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Endereco;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Preco;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CriarImovelCasoDeUso {

    private final ImovelRepository imovelRepository;

    @Transactional
    public ImovelResponseDTO executar(CriarImovelDTO dto) {
        // 1. Converte os dados brutos do DTO em Objetos de Valor do domínio
        Preco preco = Preco.of(dto.getPreco());
        Endereco endereco = Endereco.builder()
                .logradouro(dto.getLogradouro())
                .numero(dto.getNumero())
                .complemento(dto.getComplemento())
                .bairro(dto.getBairro())
                .cidade(dto.getCidade())
                .estado(dto.getEstado())
                .cep(dto.getCep())
                .build();

        // 2. Usa o Builder do agregado para criar uma nova instância
        Imovel novoImovel = Imovel.builder()
                .codigoReferencia(dto.getCodigoReferencia())
                .tipo(dto.getTipo())
                .preco(preco)
                .endereco(endereco)
                .descricao(dto.getDescricao())
                .dormitorios(dto.getDormitorios())
                .suites(dto.getSuites())
                .banheiros(dto.getBanheiros())
                .vagasGaragem(dto.getVagasGaragem())
                .area(dto.getArea())
                .caracteristicas(dto.getCaracteristicas())
                .fotos(dto.getFotos())
                .build();

        // 3. Usa o repositório (a abstração do domínio) para salvar
        Imovel imovelSalvo = imovelRepository.salvar(novoImovel);

        // 4. Retorna um DTO de resposta
        return new ImovelResponseDTO(imovelSalvo);
    }
}
