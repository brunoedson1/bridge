import br.ufjf.bridge.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RelatorioFinanceiroTest {

    @Test
    public void testRelatorioAnualSetorContabil() {
        ISetor setor = new SetorContabil();
        RelatorioFinanceiro relatorio = new RelatorioAnual(setor);
        assertEquals("Relatório Anual. Relatório detalhado pelo setor Contábil.", relatorio.gerarRelatorio());
    }

    @Test
    public void testRelatorioMensalSetorFiscal() {
        ISetor setor = new SetorFiscal();
        RelatorioFinanceiro relatorio = new RelatorioMensal(setor);
        assertEquals("Relatório Mensal. Relatório detalhado pelo setor Fiscal.", relatorio.gerarRelatorio());
    }

    @Test
    public void testRelatorioAnualSetorInvestimentos() {
        ISetor setor = new SetorInvestimentos();
        RelatorioFinanceiro relatorio = new RelatorioAnual(setor);
        assertEquals("Relatório Anual. Relatório detalhado pelo setor de Investimentos.", relatorio.gerarRelatorio());
    }

    @Test
    public void testRelatorioMensalSetorContabil() {
        ISetor setor = new SetorContabil();
        RelatorioFinanceiro relatorio = new RelatorioMensal(setor);
        assertEquals("Relatório Mensal. Relatório detalhado pelo setor Contábil.", relatorio.gerarRelatorio());
    }
}
