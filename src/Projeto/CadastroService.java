package Projeto;

import java.util.ArrayList;
import java.util.Scanner;

public class CadastroService {

    private ArrayList<Usuario> usuarios =  new ArrayList<>();

    private int proximoId = 1;

    public void cadastrar(String nome, String email, int idade){

        Usuario Usuario = new Usuario(proximoId,nome,email,idade);

        usuarios.add(Usuario);
        proximoId++;

}

public void listar(){

    if (usuarios.isEmpty()){
        System.out.println("Nenhum usuário foi cadastrado");
        return;
    }

    for (Usuario u : usuarios) {
        System.out.println(u);
    }
}

public void remover(Scanner scanner){
        System.out.println("Digite o usuário que queira remover");
        int id =  scanner.nextInt();

        usuarios.removeIf(u -> u.getId() == id);
    }
}