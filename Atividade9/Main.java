package Atividade9;

public class Main {
    public static void main(String[] args) {
        Dado dado1 = new Dado();
        Dado dado2 = new Dado();

        int resultado1 = dado1.rolar();
        int resultado2 = dado2.rolar();
        int soma = resultado1 + resultado2;

        System.out.println("Dado 1: " + resultado1);
        System.out.println("Dado 2: " + resultado2);
        System.out.println("Soma: " + soma);

        if (soma == 7 || soma == 11) {
            System.out.println("Você ganhou!");
        } else if (soma == 2 || soma == 3 || soma == 12) {
            System.out.println("Você perdeu!");
        } else {
            System.out.println("Tente de novo");
        }
    }
}