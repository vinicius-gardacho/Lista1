package Atividade4;

class Conta {
    private double saldo;
    private double limite;

    public Conta(double saldoInicial, double limite) {
        this.saldo = saldoInicial;
        this.limite = limite;
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public boolean sacar(double valor) {
        if (this.saldo + this.limite >= valor) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public boolean estaUsandoChequeEspecial() {
        return this.saldo < 0;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }
}