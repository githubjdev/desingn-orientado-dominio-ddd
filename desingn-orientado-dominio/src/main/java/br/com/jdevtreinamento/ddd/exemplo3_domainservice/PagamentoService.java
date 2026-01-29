package br.com.jdevtreinamento.ddd.exemplo3_domainservice;

import br.com.jdevtreinamento.ddd.exemplo1_entidade.ContaCorrente;
import br.com.jdevtreinamento.ddd.exemplo2.Dinheiro;

public class PagamentoService {

	public void pagar(ContaCorrente origem, ContaCorrente destino, Dinheiro valor) {
		origem.debitar(valor.valor());
		destino.depositar(valor.valor());
	}
}
