

class Lampada {
    private boolean ligada;
    private int potencia;

    public Lampada(int potencia) {
        this.potencia = potencia;
        this.ligada = false;
    }

    public void ligar() {
        this.ligada = true;
        System.out.println("Lampada ligada, potencia: " + this.potencia);
    }

    public void desligar() {
        this.ligada = false;
        System.out.println("Lampada desligada");
    }

    public void meiaLuz() {
        if (this.ligada) {
            this.potencia /= 2;
            System.out.println("Lampada em meia luz, potencia: " + this.potencia);
        }
    }
}