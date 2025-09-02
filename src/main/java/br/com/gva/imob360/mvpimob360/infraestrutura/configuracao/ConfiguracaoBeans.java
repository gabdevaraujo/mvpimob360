package br.com.gva.imob360.mvpimob360.infraestrutura.configuracao;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.AtualizarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.BuscarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.CriarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.DeletarImovelCasoDeUso;
import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.ListarImoveisCasoDeUso;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracaoBeans {
    @Bean
    public CriarImovelCasoDeUso criarImovelCasoDeUso(ImovelRepository imovelRepository) {
        return new CriarImovelCasoDeUso(imovelRepository);
    }

    @Bean
    public BuscarImovelCasoDeUso buscarImovelCasoDeUso(ImovelRepository imovelRepository) {
        return new BuscarImovelCasoDeUso(imovelRepository);
    }

    @Bean
    public ListarImoveisCasoDeUso listarImoveisCasoDeUso(ImovelRepository imovelRepository) {
        return new ListarImoveisCasoDeUso(imovelRepository);
    }

    @Bean
    public AtualizarImovelCasoDeUso atualizarImovelCasoDeUso(ImovelRepository imovelRepository) {
        return new AtualizarImovelCasoDeUso(imovelRepository);
    }

    @Bean
    public DeletarImovelCasoDeUso deletarImovelCasoDeUso(ImovelRepository imovelRepository) {
        return new DeletarImovelCasoDeUso(imovelRepository);
    }
}
