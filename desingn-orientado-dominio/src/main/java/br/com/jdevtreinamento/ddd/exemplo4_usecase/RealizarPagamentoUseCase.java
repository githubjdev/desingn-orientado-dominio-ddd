package br.com.jdevtreinamento.ddd.exemplo4_usecase;

import br.com.jdevtreinamento.ddd.exemplo1_entidade.ContaCorrente;
import br.com.jdevtreinamento.ddd.exemplo2.Dinheiro;
import br.com.jdevtreinamento.ddd.exemplo3_domainservice.PagamentoService;

public class RealizarPagamentoUseCase {

	private final ContaCorrenteRepository repository;
	private final PagamentoService pagamentoService;

	public RealizarPagamentoUseCase(ContaCorrenteRepository repository) {
		this.repository = repository;
		this.pagamentoService = new PagamentoService();
	}

	public void executar(String contaOrigem, String contaDestino, Dinheiro valor) {
		ContaCorrente origem = repository.buscarPorNumero(contaOrigem);
		ContaCorrente destino = repository.buscarPorNumero(contaDestino);

		pagamentoService.pagar(origem, destino, valor);

		repository.salvar(origem);
		repository.salvar(destino);
	}
}
