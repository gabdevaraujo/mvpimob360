package br.com.gva.imob360.mvpimob360.dominio.imovel.vo;

import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Objects;

@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public final class Preco {

    private BigDecimal valor;

    // Fábrica estática para criar instâncias
    public static Preco of(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor do preço não pode ser nulo ou negativo.");
        }
        return new Preco(valor);
    }
    
    // Fábrica estática para conveniência, a partir de uma String
    public static Preco of(String valor) {
        return of(new BigDecimal(valor));
    }

    public BigDecimal getValor() {
        return valor;
    }

    // Operações que retornam uma NOVA instância (imutabilidade)
    public Preco adicionar(Preco outro) {
        return new Preco(this.valor.add(outro.getValor()));
    }

    public Preco subtrair(Preco outro) {
        return new Preco(this.valor.subtract(outro.getValor()));
    }

    // Implementação de igualdade por valor
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Preco preco = (Preco) o;
        // Usar compareTo para igualdade semântica de BigDecimal
        return valor.compareTo(preco.valor) == 0;
    }

    @Override
    public int hashCode() {
        // Normaliza o BigDecimal para o hashCode
        return Objects.hash(valor.stripTrailingZeros());
    }

    @Override
    public String toString() {
        return "Preco{" +
                "valor=" + valor +
                '}';
    }
}
