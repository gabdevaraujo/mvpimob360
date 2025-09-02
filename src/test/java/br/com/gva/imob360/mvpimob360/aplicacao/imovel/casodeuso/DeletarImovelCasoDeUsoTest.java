package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DeletarImovelCasoDeUsoTest {

    @InjectMocks
    private DeletarImovelCasoDeUso deletarImovelCasoDeUso;

    @Mock
    private ImovelRepository imovelRepository;

    @Test
    void executar_deveChamarRepositorioParaDeletarImovel() {
        // Arrange
        Long idAmigavel = 123L;

        // Act
        deletarImovelCasoDeUso.executar(idAmigavel);

        // Assert
        verify(imovelRepository).deletar(idAmigavel);
    }
}
