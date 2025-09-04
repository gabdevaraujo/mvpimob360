package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class PublicarImovelCasoDeUso {

    private final ImovelRepository imovelRepository;
    private final BuscarImovelCasoDeUso buscarImovelCasoDeUso;

    @Transactional
    public ImovelResponseDTO executar(Long idAmigavel) {
        // Reutiliza o caso de uso de busca para encontrar o imóvel
        Imovel imovel = imovelRepository.buscarPorIdAmigavel(idAmigavel)
                .orElseThrow(() -> new ImovelNaoEncontradoException(idAmigavel));

        // Chama a regra de negócio do domínio
        imovel.publicar();

        // Salva o estado atualizado
        Imovel imovelPublicado = imovelRepository.salvar(imovel);

        // Retorna o DTO de resposta
        return new ImovelResponseDTO(imovelPublicado);
    }
}
