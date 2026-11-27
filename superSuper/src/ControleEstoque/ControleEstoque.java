package ControleEstoque;

import Menus.MenuAdm;
import Menus.Screen.Screen; // MUDEI: import novo
import csv.Csv;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import produto.Produto;

public class ControleEstoque {

    String caminhoArquivo = "./src/csv/produto.csv";
    Produto lista[];
    int qtde;
    Csv csv = new Csv();
    Scanner sc = new Scanner(System.in);

    public ControleEstoque() {
        lista = new Produto[100];
        qtde = 0;
        carregarDados();
    }

    public void menu() {

        Screen Screen = new Screen();
        // MUDEI: apaguei a linha "Scanner sc = new Scanner(System.in);" que ficava aqui
        int op;

   

        do {
            System.out.println("\nCONTROLE DE ESTOQUE");
            System.out.println("===================");
            System.out.println("0) VOLTAR");
            System.out.println("1) LISTAR");
            System.out.println("2) CADASTRAR");
            System.out.println("3) ALTERAR");
            System.out.println("4) REMOVER");
            System.out.println("5) REALIZAR COMPRA");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine()); // MUDEI: era sc.nextInt()

            if (op == 1)
                listar();
            if (op == 2)
                cadastrar();
            if (op == 3)
                alterar();
            if (op == 4)
                remover();
            if (op == 5)
                comprar();

            if (op != 0) {
                System.out.println("\nPressione ENTER para continuar.");
                sc.nextLine();
            }
        } while (op != 0);

        MenuAdm menuAdm = new MenuAdm(); // MUDEI: volta para o menu do adm
        menuAdm.menuAdm();               // MUDEI
    }

    public void cadastrar() {
        Screen.clear();
        if (qtde == lista.length) {
            System.out.println("Lista cheia!");
            return;
        }

        Produto p = new Produto();
        p.lerDados();

        if (buscar(p.id) != -1) {
            System.out.println("Já existe um produto com esse código.");
            return;
        }

        lista[qtde] = p;
        qtde++;
        salvar();
        System.out.println("Produto cadastrado!");
    }

    public void listar() {
        if (qtde == 0) {
            System.out.println("Não há produtos cadastrados.");
            return;
        }

        for (int i = 0; i < qtde; i++) {
            System.out.println("Código: " + lista[i].id
                    + " | Nome: " + lista[i].nome
                    + " | Preço: " + lista[i].preco
                    + " | Estoque: " + lista[i].estoque
                    + " | Vencimento: " + lista[i].vencimento);
        }
    }

    public void alterar() {
        listar();
        if (qtde == 0)
            return;

        System.out.print("Código do produto: ");
        int pos = buscar(sc.nextLine());
        if (pos == -1) {
            System.out.println("Produto não encontrado.");
            return;
        }

        Produto p = lista[pos];
        System.out.println("Digite os novos dados:");
        p.lerDados();
        salvar();
        System.out.println("Produto alterado!");
    }

    public void remover() {
        listar();
        if (qtde == 0)
            return;

        System.out.print("Código do produto: ");
        int pos = buscar(sc.nextLine());
        if (pos == -1) {
            System.out.println("Produto não encontrado.");
            return;
        }

        for (int i = pos; i < qtde - 1; i++) {
            lista[i] = lista[i + 1];
        }
        qtde--;
        lista[qtde] = null;
        salvar();
        System.out.println("Produto removido!");
    }

    public void comprar() {
        listar();
        if (qtde == 0)
            return;

        System.out.print("Código do produto: ");
        int pos = buscar(sc.nextLine());
        if (pos == -1) {
            System.out.println("Produto não encontrado.");
            return;
        }

        int atual, compra;
        try {
           atual = lista[pos].estoque;
            System.out.print("Quantidade para comprar: ");
            compra = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Digite números válidos.");
            return;
        }

        if (compra <= 0) {
            System.out.println("A quantidade deve ser maior que zero.");
        } else if (compra > atual) {
            System.out.println("Estoque insuficiente! Disponível: " + atual);
        } else {
            lista[pos].estoque = atual - compra;
            salvar();
            System.out.println("Compra realizada. Novo estoque: " + lista[pos].estoque);
        }
    }

    public int buscar(String id) {
        for (int i = 0; i < qtde; i++) {
            if (lista[i].id.equals(id))
                return i;
        }
        return -1;
    }

    public void salvar() {
        Produto[] produtos = new Produto[qtde];
        for (int i = 0; i < qtde; i++)
            produtos[i] = lista[i];

        if (qtde == 0) {
            try (FileWriter writer = new FileWriter(caminhoArquivo)) {
                writer.write("id;nome;preco;estoque;vencimento\n");
            } catch (IOException e) {
                System.out.println("Erro ao salvar CSV.");
            }
        } else {
            csv.salva(produtos, caminhoArquivo);
        }
    }

    public void carregarDados() {
        Produto[] produtos = csv.ler(caminhoArquivo, Produto.class);
        if (produtos == null)
            return;

        qtde = Math.min(produtos.length, lista.length);
        for (int i = 0; i < qtde; i++)
            lista[i] = produtos[i];
    }
}