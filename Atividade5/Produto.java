package Atividade5;

class Produto {
    private String nome;
    private double precoCusto;
    private double precoVenda;
    private int qtdEstoque;

    public Produto(String nome, double precoCusto, double precoVenda, int qtdEstoque) {
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
        this.qtdEstoque = qtdEstoque;
    }

    public double lucroPresumido() {
        return (precoVenda - precoCusto) * qtdEstoque;
    }

    public boolean vender(int qtd) {
        if (qtdEstoque >= qtd) {
            qtdEstoque -= qtd;
            return true;
        } else {
            System.out.println("Estoque insuficiente");
            return false;
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoCusto() {
        return precoCusto;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }
}