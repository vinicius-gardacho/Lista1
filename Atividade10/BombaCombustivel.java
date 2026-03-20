package Atividade10;

class BombaCombustivel {
    private String tipoCombustivel;
    private double valorLitro;
    private double quantidadeCombustivel;

    public BombaCombustivel(String tipoCombustivel, double valorLitro, double quantidadeCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.valorLitro = valorLitro;
        this.quantidadeCombustivel = quantidadeCombustivel;
    }

    public double abastecerPorValor(double valor) {
        double litrosNecessarios = valor / valorLitro;
        if (quantidadeCombustivel >= litrosNecessarios) {
            quantidadeCombustivel -= litrosNecessarios;
            return litrosNecessarios;
        } else {
            System.out.println("Combustível insuficiente na bomba.");
            return 0;
        }
    }

    public double abastecerPorLitro(double litros) {
        if (quantidadeCombustivel >= litros) {
            quantidadeCombustivel -= litros;
            return litros * valorLitro;
        } else {
            System.out.println("Combustível insuficiente na bomba.");
            return 0;
        }
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public double getValorLitro() {
        return valorLitro;
    }

    public double getQuantidadeCombustivel() {
        return quantidadeCombustivel;
    }
}