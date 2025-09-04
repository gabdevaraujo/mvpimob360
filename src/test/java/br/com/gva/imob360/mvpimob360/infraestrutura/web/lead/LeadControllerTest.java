package br.com.gva.imob360.mvpimob360.infraestrutura.web.lead;

import br.com.gva.imob360.mvpimob360.aplicacao.lead.casodeuso.CriarLeadCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.CriarLeadDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.LeadResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LeadController.class)
class LeadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CriarLeadCasoDeUso criarLeadCasoDeUso;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void criarLead_deveRetornarCreated() throws Exception {
        // Arrange
        CriarLeadDTO criarLeadDTO = new CriarLeadDTO();
        // Preencha o DTO com dados de teste

        Lead lead = Lead.builder()
                .imovelId(UUID.randomUUID())
                .nome("Cliente Teste")
                .email("teste@teste.com")
                .build();
        LeadResponseDTO responseDTO = new LeadResponseDTO(lead);

        when(criarLeadCasoDeUso.executar(any(CriarLeadDTO.class))).thenReturn(responseDTO);

        // Act & Assert
        mockMvc.perform(post("/v1/leads")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(criarLeadDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(lead.getId().toString()))
                .andExpect(jsonPath("$.nome").value("Cliente Teste"));
    }
}
