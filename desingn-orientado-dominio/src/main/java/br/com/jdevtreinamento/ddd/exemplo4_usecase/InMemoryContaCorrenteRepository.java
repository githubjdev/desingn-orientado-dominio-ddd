package br.com.jdevtreinamento.ddd.exemplo4_usecase;

import java.util.HashMap;
import java.util.Map;

import br.com.jdevtreinamento.ddd.exemplo1_entidade.ContaCorrente;

public class InMemoryContaCorrenteRepository implements ContaCorrenteRepository {

	private final Map<String, ContaCorrente> banco = new HashMap<>();

	public void adicionar(ContaCorrente conta) {
		banco.put(conta.getNumero(), conta);
	}

	@Override
	public ContaCorrente buscarPorNumero(String numero) {
		ContaCorrente conta = banco.get(numero);
		if (conta == null)
			throw new IllegalArgumentException("Conta não encontrada: " + numero);
		return conta;
	}

	@Override
	public void salvar(ContaCorrente conta) {
		banco.put(conta.getNumero(), conta);
	}
}
