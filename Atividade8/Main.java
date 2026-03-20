package Atividade8;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("admin", "12345");

        System.out.println("Tentativa 1 com senha errada: " + usuario.autenticar("wrong"));
        System.out.println("Tentativas falhas: " + usuario.getTentativasFalhas());

        System.out.println("Tentativa 2 com senha errada: " + usuario.autenticar("wrong2"));
        System.out.println("Tentativas falhas: " + usuario.getTentativasFalhas());

        System.out.println("Tentativa 3 com senha errada: " + usuario.autenticar("wrong3"));
        System.out.println("Bloqueado: " + usuario.isBloqueado());

        System.out.println("Tentativa com senha certa após bloqueio: " + usuario.autenticar("12345"));
    }
}