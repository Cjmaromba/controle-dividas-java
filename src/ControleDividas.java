import dominio.Pessoa;

public class ControleDividas {
    public static void main(String[] args) {
        Pessoa davi = new Pessoa();
        davi.nome = "Davi";
        davi.saldoDevedor = 78.0;
        Pessoa Kevin = new Pessoa();
        Kevin.nome = "Kevin";
        Kevin.saldoDevedor = 526.75;
        davi.registrarEmprestimo(10);
        Kevin.registrarPagamento(50);
        System.out.println(davi.nome+ " deve R$ "+davi.saldoDevedor);
        System.out.println(Kevin.nome+" deve R$ "+Kevin.saldoDevedor);
        double total = davi.saldoDevedor+Kevin.saldoDevedor;
        System.out.println("total a receber:R$ "+total);
    }
}
