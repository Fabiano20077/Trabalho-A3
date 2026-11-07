package produto;

import csv.Csv;

public class Produto {

  
    public String id, nome, preco, estoque, vencimento;

    public Produto() {
      
    }


  public Produto(String id, String nome, String preco, String estoque, String vencimento) {
    this.id = id;
    this.nome = nome;
    this.preco = preco;
    this.estoque = estoque;
    this.vencimento = vencimento;

  }

  public void imprimir(Produto lista) {
   
  }

}
