
package cliente;

import csv.Csv;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ListaClientes {

    public Cliente lista[];
    public int qtde;

    Csv csv = new Csv();

    String caminhoArquivo = "./Trabalho-A3-main/superSuper/src/csv/cliente.csv";

    public ListaClientes() {
        lista = new Cliente[100];
        qtde = 0;
    }

    public void cadastrar(Scanner sc) {

        System.out.println("Cadastro de Cliente");
        System.out.println("===================");

        if (qtde >= lista.length) {
            System.out.println("Lista de clientes cheia!");
            return;
        }

        Cliente c = new Cliente();
        c.lerDados(sc);

        adiciona(c);
        salvar();

        System.out.println("Cliente cadastrado com sucesso!");
    }

    public void adiciona(Cliente c) {

        c.id = qtde;

        lista[qtde] = c;
        qtde++;
    }

    public void remover(Scanner sc) {

        System.out.println("Remover Cliente");
        System.out.println("===================");

        imprime();

        System.out.println("Qual o código do Cliente?");
        int codigo = Integer.parseInt(sc.nextLine());

        removerItem(codigo);
        salvar();
    }

    public void alterar(Scanner sc) {

        System.out.println("ALTERAR Cliente");
        System.out.println("===================");

        imprime();

        System.out.println("Qual o código do Cliente?");
        int codigo = Integer.parseInt(sc.nextLine());

        if (codigo < 0 || codigo >= qtde) {
            System.out.println("Código inválido!");
            return;
        }

        Cliente c = lista[codigo];

        c.lerDados(sc);

        salvar();

        System.out.println("Dados do Cliente salvos com sucesso!");
    }

    public void removerItem(int codigo) {

        if (codigo < 0 || codigo >= qtde) {
            System.out.println("Código inválido!");
            return;
        }

        for (int i = codigo; i < qtde - 1; i++) {
            lista[i] = lista[i + 1];
            lista[i].id = i;
        }

        qtde--;

        lista[qtde] = null;
    }

    public void imprime() {

        for (int i = 0; i < qtde; i++) {
            lista[i].imprime(i);
        }
    }

    public void salvar() {

        Cliente clientes[] = new Cliente[qtde];

        for (int i = 0; i < qtde; i++) {
            clientes[i] = lista[i];
        }

        if (qtde == 0) {
            // A classe Csv não grava arrays vazios.
            // Mantemos somente o cabeçalho do arquivo.
            try (FileWriter writer = new FileWriter(caminhoArquivo)) {
                writer.write(
                    "id;nome;dataNascimento;email;endereço;\n"
                );
            } catch (IOException e) {
                e.printStackTrace();
            }

        } else {
            csv.salva(clientes, caminhoArquivo);
        }
    }

    public void carregarDados() {

        Cliente[] clientes = csv.ler(
            caminhoArquivo, Cliente.class
        );

        if (clientes == null) {
            return;
        }

        qtde = Math.min(clientes.length, lista.length);

        for (int i = 0; i < qtde; i++) {
            lista[i] = clientes[i];
            lista[i].id = i;
        }
    }
}
