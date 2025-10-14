package br.ufjf.bridge;

public abstract class RelatorioFinanceiro {
    protected ISetor setor;

    public RelatorioFinanceiro(ISetor setor) {
        this.setor = setor;
    }

    public abstract String gerarRelatorio();
}