package Atividade2;

public class Main {
    public static void main(String[] args) {
        Contato contato1 = new Contato("Vinicius", "42984167838");
        System.out.println("Contato 1: " + contato1.getNome() + " - " + contato1.getTelefone());

        contato1.setTelefone("123456");
        System.out.println("Não foi possivel atualizar o numero de telefone do contato 1");
    }
}
