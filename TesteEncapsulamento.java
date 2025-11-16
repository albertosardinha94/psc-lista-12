public class TesteEncapsulamento {
    public static void main(String[] args) {

        // 1. Criar nova instância
        ContaBancaria conta = new ContaBancaria();

        // 2. Tentando acessar os atributos diretamente (vai causar erro de compilação)
        // conta.saldo = 500;          // ERRO
        // conta.titular = "João";     // ERRO
        // conta.numeroConta = "123";  // ERRO

        // 3. Inicializando com Setters
        conta.setNumeroConta("12345-6");
        conta.setTitular("Maria Silva");

        // 4. Testando métodos de transação
        conta.depositar(1000);   // depósito válido
        conta.depositar(-50);    // depósito inválido

        conta.sacar(300);        // saque válido
        conta.sacar(2000);       // saque inválido (saldo insuficiente)
        conta.sacar(-10);        // saque inválido

        // 5. Imprimir saldo final usando getter
        System.out.println("Saldo final: " + conta.getSaldo());
    }
}
