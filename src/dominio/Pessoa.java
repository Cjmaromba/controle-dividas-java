package dominio;

public class Pessoa {
    public String nome;
    public double saldoDevedor;
    public void registrarPagamento(double valor){
        this.saldoDevedor-=valor;
    }

    public void registrarEmprestimo(int valor) {
        this.saldoDevedor+=valor;
    }
}
