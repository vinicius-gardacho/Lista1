package Atividade5;

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Notebook", 2000.0, 2500.0, 10);

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço de custo: " + produto.getPrecoCusto());
        System.out.println("Preço de venda: " + produto.getPrecoVenda());
        System.out.println("Quantidade em estoque: " + produto.getQtdEstoque());
        System.out.println("Lucro presumido: " + produto.lucroPresumido());

        produto.vender(5);
        System.out.println("Após venda de 5: Estoque = " + produto.getQtdEstoque());

        produto.vender(8);
        System.out.println("Estoque atual: " + produto.getQtdEstoque());
    }
}