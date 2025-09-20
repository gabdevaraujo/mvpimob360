package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.AtualizarImovelDTO;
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
public class AtualizarImovelCasoDeUso {

    private final ImovelRepository imovelRepository;

    @Transactional
    public ImovelResponseDTO executar(Long idAmigavel, AtualizarImovelDTO dto) {
        Imovel imovelExistente = imovelRepository.buscarPorIdAmigavel(idAmigavel)
                .orElseThrow(() -> new ImovelNaoEncontradoException(idAmigavel));

        // Converte os dados do DTO para Value Objects
        Preco novoPreco = Preco.of(dto.getPreco());
        Endereco novoEndereco = Endereco.builder()
                .logradouro(dto.getLogradouro())
                .numero(dto.getNumero())
                .complemento(dto.getComplemento())
                .bairro(dto.getBairro())
                .cidade(dto.getCidade())
                .estado(dto.getEstado())
                .cep(dto.getCep())
                .build();

        // Delega a lógica de atualização para o agregado de domínio
        imovelExistente.atualizarDados(
                dto.getCodigoReferencia(),
                dto.getTipo(),
                novoEndereco,
                novoPreco,
                dto.getDescricao(),
                dto.getDormitorios(),
                dto.getSuites(),
                dto.getBanheiros(),
                dto.getVagasGaragem(),
                dto.getArea(),
                dto.getCaracteristicas(),
                dto.getFotos()
        );

        // Salva o imóvel atualizado
        Imovel imovelAtualizado = imovelRepository.salvar(imovelExistente);

        return new ImovelResponseDTO(imovelAtualizado);
    }
}
