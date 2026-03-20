package Atividade3;
class Termometro  {
    public double temperaturaAtual;

    public Termometro(double temperaturaAtual) {
        this.temperaturaAtual = temperaturaAtual;
    }

    public void aumentarTemp(double valor) {
        temperaturaAtual += valor;
    }

    public void diminuirTemp(double valor) {
        temperaturaAtual -= valor;
    }

    public void exibirFahrenheit() {
        double fahrenheit = (temperaturaAtual * 9/5) + 32;
        System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
    }
}
