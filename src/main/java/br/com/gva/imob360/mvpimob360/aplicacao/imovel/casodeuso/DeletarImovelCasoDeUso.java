package br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso;

import br.com.gva.imob360.mvpimob360.dominio.imovel.repositorio.ImovelRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class DeletarImovelCasoDeUso {

    private final ImovelRepository imovelRepository;

    public void executar(Long id) {
        imovelRepository.deletar(id);
    }
}
