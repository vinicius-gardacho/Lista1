package Atividade4;

public class Main {
    public static void main(String[] args) {
        Conta conta = new Conta(100.0, 200.0);

        System.out.println("Saldo inicial: " + conta.getSaldo());
        System.out.println("Limite: " + conta.getLimite());

        conta.depositar(50.0);
        System.out.println("Após depósito de 50: " + conta.getSaldo());

        conta.sacar(120.0);
        System.out.println("Após saque de 120: " + conta.getSaldo());

        conta.sacar(150.0);
        System.out.println("Após saque de 150: " + conta.getSaldo());

        if (conta.estaUsandoChequeEspecial()) {
            System.out.println("A conta está usando o cheque especial.");
        } else {
            System.out.println("A conta não está usando o cheque especial.");
        }
    }
}