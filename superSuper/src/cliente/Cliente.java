
package cliente;

import java.util.Scanner;

public class Cliente {

    public int id;
    String nome;
    String dataNascimento;
    String email;
    String endereço;

    public Cliente() {

    }

    public Cliente(int id, String nome, String dataNascimento,
                   String email, String endereço) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.endereço = endereço;
    }

    public void imprime() {
        System.out.println(
            "ID: " + id +
            " |Nome: " + nome +
            " |Data de nascimento: " + dataNascimento +
            " |Email: " + email +
            " |Endereço: " + endereço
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

        System.out.println("Qual a data de nascimento?");
        this.dataNascimento = sc.nextLine();

        System.out.println("Qual o email?");
        this.email = sc.nextLine();

        System.out.println("Qual o endereço?");
        this.endereço = sc.nextLine();
    }
}
