package br.com.fiap.globaljava.modelos;

public class Usuario {

    private int id;
    private String nome;
    private String email;
    private String cidade;

    public Usuario(int id, String nome, String email, String cidade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cidade = cidade;
    }

    public void receberAlerta(Alerta alerta) {
        System.out.println(nome + " recebeu: " + alerta.gerarAlerta());
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", cidade='" + cidade + '\'' +
                '}';
    }
}