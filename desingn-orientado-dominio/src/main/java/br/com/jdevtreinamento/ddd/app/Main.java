package br.com.jdevtreinamento.ddd.app;

import java.math.BigDecimal;

import br.com.jdevtreinamento.ddd.exemplo1_entidade.ContaCorrente;
import br.com.jdevtreinamento.ddd.exemplo2.Dinheiro;
import br.com.jdevtreinamento.ddd.exemplo4_usecase.InMemoryContaCorrenteRepository;
import br.com.jdevtreinamento.ddd.exemplo4_usecase.RealizarPagamentoUseCase;

public class Main {

	public static void main(String[] args) {

		ContaCorrente contaA = new ContaCorrente("0001", new BigDecimal("1000.00"));
		ContaCorrente contaB = new ContaCorrente("0002", new BigDecimal("200.00"));

		InMemoryContaCorrenteRepository repository = new InMemoryContaCorrenteRepository();
		repository.adicionar(contaA);
		repository.adicionar(contaB);

		RealizarPagamentoUseCase useCase = new RealizarPagamentoUseCase(repository);

		System.out.println("Saldo inicial A: " + contaA.getSaldo());
		System.out.println("Saldo inicial B: " + contaB.getSaldo());

		useCase.executar("0001", "0002", new Dinheiro(new BigDecimal("150.00")));

		System.out.println("Saldo final A: " + contaA.getSaldo());
		System.out.println("Saldo final B: " + contaB.getSaldo());
	}
}
