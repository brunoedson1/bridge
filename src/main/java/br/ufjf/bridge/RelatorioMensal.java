package br.ufjf.bridge;

public class RelatorioMensal extends RelatorioFinanceiro {
    public RelatorioMensal(ISetor setor) {
        super(setor);
    }

    public String gerarRelatorio() {
        return "Relatório Mensal. " + setor.detalharRelatorio();
    }
}
