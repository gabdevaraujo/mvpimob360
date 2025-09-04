package br.com.gva.imob360.mvpimob360.aplicacao.lead.casodeuso;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.ImovelNaoEncontradoException;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.CriarLeadDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.LeadResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;
import br.com.gva.imob360.mvpimob360.dominio.lead.repositorio.LeadRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CriarLeadCasoDeUso {

    private final LeadRepository leadRepository;
    private final ImovelRepository imovelRepository;

    @Transactional
    public LeadResponseDTO executar(CriarLeadDTO criarLeadDTO) {
        // Validar se o imóvel existe
        imovelRepository.buscarPorId(criarLeadDTO.getImovelId())
                .orElseThrow(() -> new ImovelNaoEncontradoException(criarLeadDTO.getImovelId()));

        Lead novoLead = Lead.builder()
                .imovelId(criarLeadDTO.getImovelId())
                .nome(criarLeadDTO.getNome())
                .email(criarLeadDTO.getEmail())
                .telefone(criarLeadDTO.getTelefone())
                .mensagem(criarLeadDTO.getMensagem())
                .build();

        Lead leadSalvo = leadRepository.salvar(novoLead);

        // Aqui, futuramente, poderia entrar a lógica de notificação

        return new LeadResponseDTO(leadSalvo);
    }
}
