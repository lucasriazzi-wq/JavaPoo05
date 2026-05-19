
public class ContaBancaria {

    public String titular;
    public String numeroConta;
    public double saldo;

    public ContaBancaria() {
    }

    public void depositar(double valor) {

        if (valor > 0) {

            saldo += valor;

        } else {

            System.out.println("Valor inválido para depósito");
        }
    }

    public void sacar(double valor) {

        if (saldo >= valor) {

            saldo -= valor;

        } else {

            System.out.println("Saldo insuficiente");
        }
    }

    public void exibirExtrato() {

        System.out.println("====== Extrato ======");
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("=====================");
    }
}
