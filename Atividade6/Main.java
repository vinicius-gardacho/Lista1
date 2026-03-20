package Atividade6;

public class Main {
    public static void main(String[] args) {
        Musica musica = new Musica("Bohemian Rhapsody", "Queen", 355);

        System.out.println("Título: " + musica.getTitulo());
        System.out.println("Artista: " + musica.getArtista());
        System.out.println("Duração: " + musica.getDuracao() + " segundos");
        System.out.println("Duração formatada: " + musica.getDuracaoFormatada());
    }
}