package Atividade7;

public class Main {
    public static void main(String[] args) {
        Elevador elevador = new Elevador(500.0);

        System.out.println("Andar atual: " + elevador.getAndarAtual());
        System.out.println("Peso atual: " + elevador.getPesoAtual());
        System.out.println("Peso máximo: " + elevador.getPesoMaximo());

        elevador.entrar(70.0);
        System.out.println("Após entrada de 70kg: Peso atual = " + elevador.getPesoAtual());

        elevador.entrar(80.0);
        System.out.println("Após entrada de 80kg: Peso atual = " + elevador.getPesoAtual());

        elevador.entrar(400.0);

        elevador.subir(5);
        System.out.println("Andar atual: " + elevador.getAndarAtual());

        elevador.sair(50.0);
        System.out.println("Após saída de 50kg: Peso atual = " + elevador.getPesoAtual());
    }
}