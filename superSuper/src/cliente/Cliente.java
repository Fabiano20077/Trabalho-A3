
package cliente;

import java.util.Scanner;

public class Cliente {

    public int id;
   public String nome;
   public String cpf;
    String dataNascimento;
    String email;
    String telefone;
    String senha;

    public Cliente() {

    }

    public Cliente(int id, String nome, String cpf, String dataNascimento,
                   String email, String telefone, String senha) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;
    }

    public void imprime() {
        System.out.println(
            "ID: " + id +
            " |Nome: " + nome +
            " |CPF:  " + cpf +   
            " |Data de nascimento: " + dataNascimento +
            " |Email: " + email +
            " |Telefone: " + telefone
        );
    }

    public void imprime(int ID) {
        imprime();
    }

    public void lerDados(Scanner sc) {

        System.out.println("LER DADOS DO CLIENTE");
        System.out.println("====================");

        System.out.println("Qual o nome?");
        this.nome = sc.nextLine();

        System.out.println("Qual e o cpf?");
        this.cpf = sc.nextLine();
        
        System.out.println("Qual a data de nascimento?");
        this.dataNascimento = sc.nextLine();

        System.out.println("Qual o email?");
        this.email = sc.nextLine();

        System.out.println("Qual o telefone?");
        this.telefone = sc.nextLine();
    }
}
