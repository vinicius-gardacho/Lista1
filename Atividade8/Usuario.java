package Atividade8;

class Usuario {
    private String login;
    private String senha;
    private int tentativasFalhas;
    private boolean bloqueado;

    public Usuario(String login, String senha) {
        this.login = login;
        this.senha = senha;
        this.tentativasFalhas = 0;
        this.bloqueado = false;
    }

    public boolean autenticar(String senhaTentada) {
        if (bloqueado) {
            System.out.println("Usuário bloqueado devido a muitas tentativas falhidas.");
            return false;
        }

        if (senhaTentada.equals(senha)) {
            tentativasFalhas = 0;
            return true;
        } else {
            tentativasFalhas++;
            if (tentativasFalhas >= 3) {
                bloqueado = true;
                System.out.println("Usuário bloqueado após 3 tentativas falhidas.");
            }
            return false;
        }
    }

    public String getLogin() {
        return login;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public int getTentativasFalhas() {
        return tentativasFalhas;
    }
}