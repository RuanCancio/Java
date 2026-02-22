package MyProjects.Project01_Bank;

public class Bank {
    private String name;
    private double saldo;

    public Bank(String name, double saldoInicial) {
        this.name = name;
        this.saldo = Math.max(0, saldoInicial);
    }

    public void Depositar(double Valor) {
        if (Valor <= 0) {
            System.out.println("Valor invalido!");
        } else {
            this.saldo += Valor;
            System.out.println("Valor depositado com sucesso!");
        }
    }

    public void Sacar(double Valor) {
        if (saldo < Valor) {
            System.out.println("Saldo insuficiente!");
        } else {
            this.saldo -= Valor;
            System.out.println("Valor Retirado com sucesso!");
        }

    }

    public void getSaldo() {
        System.out.println("Seu saldo é R$" + this.saldo);
    }


   public String Users() {
       return "Usuário: " + name + ", Saldo: R$ " + saldo;

   }
}
