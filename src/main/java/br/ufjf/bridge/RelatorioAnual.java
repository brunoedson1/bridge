package br.ufjf.bridge;

import br.ufjf.bridge.RelatorioFinanceiro;

public class RelatorioAnual extends RelatorioFinanceiro {
    public RelatorioAnual(ISetor setor) {
        super(setor);
    }

    public String gerarRelatorio() {
        return "Relatório Anual. " + setor.detalharRelatorio();
    }
}

