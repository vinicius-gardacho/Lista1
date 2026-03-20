package Atividade7;

class Elevador {
    private int andarAtual;
    private double pesoAtual;
    private double pesoMaximo;

    public Elevador(double pesoMaximo) {
        this.andarAtual = 0;
        this.pesoAtual = 0.0;
        this.pesoMaximo = pesoMaximo;
    }

    public void entrar(double pesoPessoa) {
        if (pesoAtual + pesoPessoa > pesoMaximo) {
            System.out.println("Alerta de sobrecarga: Não é possível entrar. Peso excederia o limite.");
        } else {
            pesoAtual += pesoPessoa;
        }
    }

    public void sair(double pesoPessoa) {
        if (pesoPessoa > pesoAtual) {
            System.out.println("Erro: Não é possível sair mais peso do que o atual.");
        } else {
            pesoAtual -= pesoPessoa;
        }
    }

    public void subir(int andar) {
        if (pesoAtual > pesoMaximo) {
            System.out.println("Alerta de sobrecarga: Não é possível subir. Peso atual excede o limite.");
        } else {
            andarAtual = andar;
        }
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public double getPesoAtual() {
        return pesoAtual;
    }

    public double getPesoMaximo() {
        return pesoMaximo;
    }
}