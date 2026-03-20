package Atividade2;

class Contato {
    private String nome;
    private String telefone;

    public Contato(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone){
        if (String.valueOf(telefone).length() < 8) {
            System.out.println("Erro: Número de telefone inválido. O número deve conter pelo menos 8 dígitos.");
        } else {
            this.telefone = telefone;
        }
    }

}
