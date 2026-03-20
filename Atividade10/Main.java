package Atividade10;

public class Main {
    public static void main(String[] args) {
        BombaCombustivel bomba = new BombaCombustivel("Gasolina", 5.50, 1000.0);

        System.out.println("Tipo: " + bomba.getTipoCombustivel());
        System.out.println("Valor por litro: " + bomba.getValorLitro());
        System.out.println("Quantidade inicial: " + bomba.getQuantidadeCombustivel() + " litros");

        double litrosAbastecidos = bomba.abastecerPorValor(55.0);
        System.out.println("Abastecido por R$55.00: " + litrosAbastecidos + " litros");
        System.out.println("Quantidade restante: " + bomba.getQuantidadeCombustivel() + " litros");

        double precoPago = bomba.abastecerPorLitro(20.0);
        System.out.println("Abastecido 20 litros: R$" + precoPago);
        System.out.println("Quantidade restante: " + bomba.getQuantidadeCombustivel() + " litros");

        bomba.abastecerPorLitro(2000.0);
    }
}