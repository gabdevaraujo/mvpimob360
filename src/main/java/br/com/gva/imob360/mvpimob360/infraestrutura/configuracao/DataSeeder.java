package br.com.gva.imob360.mvpimob360.infraestrutura.configuracao;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.dto.ImovelFiltroDTO;
import br.com.gva.imob360.mvpimob360.dominio.imovel.agregado.Imovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.enums.TipoImovel;
import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Endereco;
import br.com.gva.imob360.mvpimob360.dominio.imovel.vo.Preco;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@Profile("dev") // Só executa este componente quando o perfil 'dev' estiver ativo
@AllArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private final ImovelRepository imovelRepository;

    @Override
    public void run(String... args) throws Exception {
        if (imovelRepository.buscarPorFiltro(new ImovelFiltroDTO(), Pageable.unpaged()).isEmpty()) {
            log.info(">>> Populando banco de dados com dados de teste...");

            // Imóvel 1
            Endereco endereco1 = Endereco.builder()
                    .logradouro("Rua das Gaivotas").numero("123").bairro("Ingleses")
                    .cidade("Florianópolis").estado("SC").cep("88058-000").build();

            Imovel imovel1 = Imovel.builder()
                    .codigoReferencia("AP002").tipo(TipoImovel.APARTAMENTO).endereco(endereco1)
                    .preco(Preco.of("450000.00")).descricao("Apartamento 2 quartos perto da praia")
                    .dormitorios(2).banheiros(1).area(new BigDecimal("68.0"))
                    .caracteristicas(List.of("Sacada", "Churrasqueira", "Vaga de garagem")).build();
            imovel1.publicar();
            imovelRepository.salvar(imovel1);

            // Imóvel 2
            Endereco endereco2 = Endereco.builder()
                    .logradouro("Av. Central").numero("789").bairro("Centro")
                    .cidade("São Paulo").estado("SP").cep("01010-010").build();

            Imovel imovel2 = Imovel.builder()
                    .codigoReferencia("SC001").tipo(TipoImovel.SALA_COMERCIAL).endereco(endereco2)
                    .preco(Preco.of("1200000.00")).descricao("Sala comercial ampla em prédio moderno")
                    .banheiros(2).area(new BigDecimal("150.0"))
                    .caracteristicas(List.of("Recepção", "Ar condicionado central", "2 vagas")).build();
            imovel2.publicar();
            imovelRepository.salvar(imovel2);

            log.info(">>> Dados de teste inseridos com sucesso!");
        } else {
            log.info(">>> O banco de dados já contém dados. Nenhum dado de teste foi inserido.");
        }
    }
}
