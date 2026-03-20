package Atividade3;
public class Main {

    public static void main(String[] args) {
        Termometro termometro = new Termometro(25);
        termometro.aumentarTemp(5);
        System.out.println("Temperatura atual: " + termometro.temperaturaAtual + "°C");
        termometro.diminuirTemp(3);
        System.out.println("Temperatura atual: " + termometro.temperaturaAtual + "°C");
        termometro.exibirFahrenheit();
    }
}
