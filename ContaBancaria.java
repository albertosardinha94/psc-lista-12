public class ContaBancaria {

    // Atributos privados
    private String numeroConta;
    private String titular;
    private double saldo;

    // Getter e Setter de numeroConta
    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        if (numeroConta == null || numeroConta.isEmpty()) {
            System.out.println("Número da conta não pode ser nulo ou vazio.");
        } else {
            this.numeroConta = numeroConta;
        }
    }

    // Getter e Setter de titular
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular == null || titular.isEmpty()) {
            System.out.println("O nome do titular não pode ser nulo ou vazio.");
        } else {
            this.titular = titular;
        }
    }

    // Getter somente para saldo (somente leitura)
    public double getSaldo() {
        return saldo;
    }

    // Método de depósito
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso! Novo saldo: " + saldo);
        } else {
            System.out.println("Erro: o valor do depósito deve ser positivo.");
        }
    }

    // Método de saque
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: o valor do saque deve ser positivo.");
        } else if (valor > saldo) {
            System.out.println("Erro: saldo insuficiente para saque.");
        } else {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso! Novo saldo: " + saldo);
        }
    }
}
