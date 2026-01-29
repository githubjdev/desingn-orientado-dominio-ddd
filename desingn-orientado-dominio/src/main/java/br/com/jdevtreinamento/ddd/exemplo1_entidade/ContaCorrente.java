package br.com.jdevtreinamento.ddd.exemplo1_entidade;

import java.math.BigDecimal;

public class ContaCorrente {
	private final String numero;
	private BigDecimal saldo;

	public ContaCorrente(String numero, BigDecimal saldoInicial) {
		this.numero = numero;
		this.saldo = saldoInicial;
	}

	public void depositar(BigDecimal valor) {
		if (valor.compareTo(BigDecimal.ZERO) <= 0)
			throw new IllegalArgumentException("Depósito inválido");
		saldo = saldo.add(valor);
	}

	public void debitar(BigDecimal valor) {
		if (valor.compareTo(BigDecimal.ZERO) <= 0)
			throw new IllegalArgumentException("Débito inválido");

		if (saldo.compareTo(valor) < 0)
			throw new IllegalStateException("Saldo insuficiente");

		saldo = saldo.subtract(valor);
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public String getNumero() {
		return numero;
	}
}
