import java.util.ArrayList;
import java.util.List;

public class Conta implements IConta {
    private String titular;
    private String tipoDeConta;
    protected double saldo;

    //criar lista Extrato
    private List<String> historico = new ArrayList<>();

    public Conta() {
    }

    public Conta(String titular, String tipoDeConta, double saldo) {
        this.titular = titular;
        this.tipoDeConta = tipoDeConta;
        this.saldo = saldo;
    }
    // CRIAR CONSTRUTORES
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getTipoDeConta() {
        return tipoDeConta;
    }

    public void setTipoDeConta(String tipoDeConta) {
        this.tipoDeConta = tipoDeConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public List<String> getHistorico(){return historico;}
    public void setHistorico(List<String> historico) {}

    //CRIAR METODOS
    public void depositar(double valor) {
        this.saldo += valor;
        //anotar no extrato
        historico.add("Depósito no valor de: R$" + valor);
    }
    public boolean sacar(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            historico.add("Saque no valor de: R$" + valor);
            return true;// SAQUE CONCLUIDO
        } else {
            System.out.println("Saldo insuficiente");
            return false; // Promessa cumprida: não deu para sacar.
        }
    }
    public void mostrarExtrato() {
        System.out.println("=== EXTRATO " + tipoDeConta.toUpperCase() + " ===");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma movimentação foi realizado");
        } else {
            for (String acao : historico) {
                System.out.println(acao);
            }
            System.out.println("Saldo final:" + saldo);
        }
    }
}
