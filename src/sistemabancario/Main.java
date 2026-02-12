package sistemabancario;

public class Main {
    static void main(String[] args) {
        Cliente fulano = new Cliente();
        fulano.setNome("Fulano");
        fulano.setCpf("16706292605");

        Conta contaFulano = new Conta(fulano, 1500, 1000);
        System.out.println("Saldo da conta fulano: " + contaFulano.getSaldo());

        Banco sistemaBancario = new Banco();

        System.out.println("Saldo antes do deposito:");
        contaFulano.imprimirSaldo();

        System.out.println("Depositando 1050 reais");
        sistemaBancario.depositar(contaFulano, 1050);

        System.out.println("Saldo depois do deposito:");
        contaFulano.imprimirSaldo();

        sistemaBancario.sacar(contaFulano, 500);
        contaFulano.imprimirSaldo();
    }
}
