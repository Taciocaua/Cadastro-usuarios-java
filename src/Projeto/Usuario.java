package Projeto;

public class Usuario {

    private int id;
    private String nome;
    private String email;
    private int idade;

    public Usuario(int id, String nome, String email, int idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public int getId() {
        return id;
    }

    public String toString(){
        return "ID: " + id +
                "| Nome: " + nome +
                "| Email: " + email +
                "| Idade: " + idade;
    }
}