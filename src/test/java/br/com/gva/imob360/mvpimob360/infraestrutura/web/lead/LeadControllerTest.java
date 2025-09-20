package br.com.gva.imob360.mvpimob360.infraestrutura.web.lead;

import br.com.gva.imob360.mvpimob360.aplicacao.lead.casodeuso.CriarLeadCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.casodeuso.ListarLeadsCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.CriarLeadDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.lead.dto.LeadResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.lead.agregado.Lead;
import br.com.gva.imob360.mvpimob360.infraestrutura.seguranca.jwt.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LeadController.class)
@Import({br.com.gva.imob360.mvpimob360.infraestrutura.configuracao.SecurityConfig.class, JwtUtil.class})
class LeadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CriarLeadCasoDeUso criarLeadCasoDeUso;

    @MockBean
    private ListarLeadsCasoDeUso listarLeadsCasoDeUso;

    @MockBean
    private UserDetailsService userDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JwtUtil jwtUtil;

    private String adminToken;

    @BeforeEach
    void setUp() {
        UserDetails adminDetails = User.withUsername("admin").password("password").roles("ADMIN").build();
        when(userDetailsService.loadUserByUsername("admin")).thenReturn(adminDetails);
        adminToken = jwtUtil.generateToken(adminDetails);
    }

    @Test
    void criarLead_deveRetornarCreated() throws Exception {
        // Arrange
        CriarLeadDTO criarLeadDTO = new CriarLeadDTO();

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

    @Test
    void listarLeads_comAdmin_deveRetornarOk() throws Exception {
        // Arrange
        when(listarLeadsCasoDeUso.executar(any(Pageable.class)))
                .thenReturn(new PageImpl<>(Collections.emptyList()));

        // Act & Assert
        mockMvc.perform(get("/v1/leads")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    void listarLeads_semAutenticacao_deveRetornarForbidden() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/v1/leads"))
                .andExpect(status().isForbidden());
    }
}
