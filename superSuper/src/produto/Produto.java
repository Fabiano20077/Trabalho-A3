package produto;
import java.util.Scanner;

import csv.Csv;

public class Produto {

  

  public String id, nome, vencimento;
  public double preco; 
  public int estoque; 
  public Produto() {

  }

  public Produto(String id, String nome, double preco, int estoque, String vencimento) {
    this.id = id;
    this.nome = nome;
    this.preco = preco;
    this.estoque = estoque;
    this.vencimento = vencimento;

  }

  public void imprimir(Produto lista) {

  }
 public void lerDados() {
        Scanner sc = new Scanner(System.in);
        System.out.println("LER DADOS DO PRODUTO...");
        System.out.println("====================");
        System.out.println("Qual o Código do produto?");
        this.id = sc.nextLine();
        System.out.println("Qual o nome?");
        this.nome = sc.nextLine();
        System.out.println("Qual o preço?");
        this.preco = sc.nextLine();
        System.out.println("Qual o estoque do produto?");
        this.estoque = sc.nextLine();
        System.out.println("Qual o vencimento?");
        this.vencimento = sc.nextLine();
        sc.close();
    }
}
