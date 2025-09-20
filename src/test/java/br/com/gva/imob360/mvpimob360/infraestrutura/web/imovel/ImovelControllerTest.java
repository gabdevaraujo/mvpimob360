package br.com.gva.imob360.mvpimob360.infraestrutura.web.imovel;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.*;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.AtualizarImovelDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.CriarImovelDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelResponseDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.StatusImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import br.com.gva.imob360.mvpimob360.infraestrutura.seguranca.jwt.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ImovelController.class)
@Import({br.com.gva.imob360.mvpimob360.infraestrutura.configuracao.SecurityConfig.class, JwtUtil.class})
class ImovelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CriarImovelCasoDeUso criarImovelCasoDeUso;
    @MockBean
    private BuscarImovelCasoDeUso buscarImovelCasoDeUso;
    @MockBean
    private ListarImoveisCasoDeUso listarImoveisCasoDeUso;
    @MockBean
    private AtualizarImovelCasoDeUso atualizarImovelCasoDeUso;
    @MockBean
    private DeletarImovelCasoDeUso deletarImovelCasoDeUso;
    @MockBean
    private PublicarImovelCasoDeUso publicarImovelCasoDeUso;
    @MockBean
    private DesativarImovelCasoDeUso desativarImovelCasoDeUso;
    @MockBean
    private VenderImovelCasoDeUso venderImovelCasoDeUso;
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
    void criarImovel_deveRetornarCreated() throws Exception {
        // Arrange
        CriarImovelDTO criarImovelDTO = CriarImovelDTO.builder().build();
        ImovelResponseDTO imovelResponseDTO = ImovelResponseDTO.builder().idAmigavel(1L).build();
        when(criarImovelCasoDeUso.executar(any(CriarImovelDTO.class))).thenReturn(imovelResponseDTO);

        // Act & Assert
        mockMvc.perform(post("/v1/imoveis")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(criarImovelDTO)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.idAmigavel").value(1L));
    }

    @Test
    void buscarImovelPorIdAmigavel_deveRetornarOk() throws Exception {
        // Arrange
        Long idAmigavel = 1L;
        ImovelResponseDTO imovelResponseDTO = ImovelResponseDTO.builder().idAmigavel(idAmigavel).build();
        when(buscarImovelCasoDeUso.executar(idAmigavel)).thenReturn(imovelResponseDTO);

        // Act & Assert
        mockMvc.perform(get("/v1/imoveis/{idAmigavel}", idAmigavel))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idAmigavel").value(idAmigavel));
    }

    @Test
    void listarImoveis_deveRetornarPaginaDeImoveis() throws Exception {
        // Arrange
        when(listarImoveisCasoDeUso.executar(any(ImovelFiltroDTO.class), any(Pageable.class)))
                .thenReturn(new PageImpl<>(Collections.emptyList()));
        ArgumentCaptor<ImovelFiltroDTO> filtroCaptor = ArgumentCaptor.forClass(ImovelFiltroDTO.class);
        ArgumentCaptor<Pageable> pageableCaptor = ArgumentCaptor.forClass(Pageable.class);

        // Act & Assert
        mockMvc.perform(get("/v1/imoveis")
                        .param("tipo", "APARTAMENTO")
                        .param("cidade", "Curitiba")
                        .param("status", "DISPONIVEL")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalPages").exists())
                .andExpect(jsonPath("$.totalElements").exists());

        verify(listarImoveisCasoDeUso).executar(filtroCaptor.capture(), pageableCaptor.capture());
        ImovelFiltroDTO filtro = filtroCaptor.getValue();
        assertThat(filtro.getTipo()).isEqualTo(TipoImovel.APARTAMENTO);
        assertThat(filtro.getCidade()).isEqualTo("Curitiba");
        assertThat(filtro.getStatus()).isEqualTo(StatusImovel.DISPONIVEL);
        assertThat(filtro.getBairro()).isNull();

        Pageable pageable = pageableCaptor.getValue();
        assertThat(pageable.getPageNumber()).isEqualTo(0);
        assertThat(pageable.getPageSize()).isEqualTo(10);
    }

    @Test
    void atualizarImovel_deveRetornarOk() throws Exception {
        // Arrange
        Long idAmigavel = 1L;
        AtualizarImovelDTO atualizarImovelDTO = AtualizarImovelDTO.builder().build();
        ImovelResponseDTO imovelResponseDTO = ImovelResponseDTO.builder().idAmigavel(idAmigavel).build();
        when(atualizarImovelCasoDeUso.executar(eq(idAmigavel), any(AtualizarImovelDTO.class))).thenReturn(imovelResponseDTO);

        // Act & Assert
        mockMvc.perform(put("/v1/imoveis/{idAmigavel}", idAmigavel)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(atualizarImovelDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idAmigavel").value(idAmigavel));
    }

    @Test
    void deletarImovel_deveRetornarNoContent() throws Exception {
        // Arrange
        Long idAmigavel = 1L;
        doNothing().when(deletarImovelCasoDeUso).executar(idAmigavel);

        // Act & Assert
        mockMvc.perform(delete("/v1/imoveis/{idAmigavel}", idAmigavel)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNoContent());
    }

    @Test
    void publicarImovel_deveRetornarOk() throws Exception {
        // Arrange
        Long idAmigavel = 1L;
        ImovelResponseDTO imovelResponseDTO = ImovelResponseDTO.builder()
                .idAmigavel(idAmigavel)
                .status(StatusImovel.DISPONIVEL)
                .build();
        when(publicarImovelCasoDeUso.executar(idAmigavel)).thenReturn(imovelResponseDTO);

        // Act & Assert
        mockMvc.perform(post("/v1/imoveis/{idAmigavel}/publicar", idAmigavel)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idAmigavel").value(idAmigavel))
                .andExpect(jsonPath("$.status").value(StatusImovel.DISPONIVEL.toString()));
    }

    @Test
    void desativarImovel_deveRetornarOk() throws Exception {
        // Arrange
        Long idAmigavel = 1L;
        ImovelResponseDTO imovelResponseDTO = ImovelResponseDTO.builder()
                .idAmigavel(idAmigavel)
                .status(StatusImovel.DESATIVADO)
                .build();
        when(desativarImovelCasoDeUso.executar(idAmigavel)).thenReturn(imovelResponseDTO);

        // Act & Assert
        mockMvc.perform(post("/v1/imoveis/{idAmigavel}/desativar", idAmigavel)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idAmigavel").value(idAmigavel))
                .andExpect(jsonPath("$.status").value(StatusImovel.DESATIVADO.toString()));
    }

    @Test
    void venderImovel_deveRetornarOk() throws Exception {
        // Arrange
        Long idAmigavel = 1L;
        ImovelResponseDTO imovelResponseDTO = ImovelResponseDTO.builder()
                .idAmigavel(idAmigavel)
                .status(StatusImovel.VENDIDO)
                .build();
        when(venderImovelCasoDeUso.executar(idAmigavel)).thenReturn(imovelResponseDTO);

        // Act & Assert
        mockMvc.perform(post("/v1/imoveis/{idAmigavel}/vender", idAmigavel)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idAmigavel").value(idAmigavel))
                .andExpect(jsonPath("$.status").value(StatusImovel.VENDIDO.toString()));
    }

    @Test
    void criarImovel_semAutenticacao_deveRetornarForbidden() throws Exception {
        // Arrange
        CriarImovelDTO criarImovelDTO = CriarImovelDTO.builder().build();

        // Act & Assert
        mockMvc.perform(post("/v1/imoveis")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(criarImovelDTO)))
                .andExpect(status().isForbidden());
    }
}
