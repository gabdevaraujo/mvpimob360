package br.com.gva.imob360.mvpimob360.infraestrutura.web.lead;

import br.com.gva.imob360.mvpimob360.aplicacao.lead.casodeuso.CriarLeadCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.CriarLeadDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.LeadResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/v1/leads")
@AllArgsConstructor
public class LeadController {

    private final CriarLeadCasoDeUso criarLeadCasoDeUso;

    @PostMapping
    public ResponseEntity<LeadResponseDTO> criarLead(@RequestBody CriarLeadDTO criarLeadDTO) {
        LeadResponseDTO leadCriado = criarLeadCasoDeUso.executar(criarLeadDTO);
        // Simplificando o retorno para 201 Created sem Location header por enquanto
        return ResponseEntity.status(201).body(leadCriado);
    }
}
