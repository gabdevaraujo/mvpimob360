package br.com.gva.imob360.mvpimob360.dominio.imovel.vo;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.util.Objects;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public final class Endereco {

    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    @Builder(toBuilder = true)
    public static Endereco newEndereco(String logradouro, String numero, String complemento, String bairro, String cidade, String estado, String cep) {
        // Garante que os campos essenciais não sejam nulos
        Objects.requireNonNull(logradouro, "Logradouro não pode ser nulo.");
        Objects.requireNonNull(bairro, "Bairro não pode ser nulo.");
        Objects.requireNonNull(cidade, "Cidade não pode ser nula.");
        Objects.requireNonNull(estado, "Estado não pode ser nulo.");
        Objects.requireNonNull(cep, "CEP não pode ser nulo.");
        
        return new Endereco(logradouro, numero, complemento, bairro, cidade, estado, cep);
    }

    // Implementação de igualdade por valor
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Endereco endereco = (Endereco) o;
        return logradouro.equals(endereco.logradouro) &&
                Objects.equals(numero, endereco.numero) &&
                Objects.equals(complemento, endereco.complemento) &&
                bairro.equals(endereco.bairro) &&
                cidade.equals(endereco.cidade) &&
                estado.equals(endereco.estado) &&
                cep.equals(endereco.cep);
    }

    @Override
    public int hashCode() {
        return Objects.hash(logradouro, numero, complemento, bairro, cidade, estado, cep);
    }

    @Override
    public String toString() {
        // Um toString útil para logs e debug
        return String.format("%s, %s - %s, %s - %s, CEP: %s",
                logradouro, numero, bairro, cidade, estado, cep);
    }
}
