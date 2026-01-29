package br.com.jdevtreinamento.ddd.exemplo4_usecase;

import br.com.jdevtreinamento.ddd.exemplo1_entidade.ContaCorrente;

public interface ContaCorrenteRepository {
	ContaCorrente buscarPorNumero(String numero);

	void salvar(ContaCorrente conta);
}
