package br.com.jdevtreinamento.ddd.exemplo2;

import java.math.BigDecimal;

public record Dinheiro(BigDecimal valor) {

    public Dinheiro {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Valor inválido");
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(this.valor.add(outro.valor));
    }

    public Dinheiro subtrair(Dinheiro outro) {
        return new Dinheiro(this.valor.subtract(outro.valor));
    }
}
