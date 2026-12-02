package RealizarComprar;

import cliente.ListaClientes;
import java.util.Scanner;
import produto.ListaProdutos;
import produto.Produto;


public class Comprar {

    public void realizar() {
        Scanner sc = new Scanner(System.in);

        ListaClientes listaClientes = new ListaClientes();
        listaClientes.carregarDados();
        ListaProdutos listaProdutos = new ListaProdutos();
        listaProdutos.carregarDados();

       
        System.out.println("Sou cadastrado? (S/N)");
        String resposta = sc.nextLine();

       
        if (resposta.equalsIgnoreCase("S")) {
            System.out.println("Digite o CPF:");
            String cpf = sc.nextLine();

            boolean achou = false;
            for (int i = 0; i < listaClientes.qtde; i++) {
                if (listaClientes.lista[i].cpf.equals(cpf)) {
                    System.out.println("Cliente: " + listaClientes.lista[i].nome);
                    achou = true;
                }
            }
            if (achou == false) {
                System.out.println("Cliente não encontrado.");
            }
        }

       
        System.out.println();
        listaProdutos.imprime();
        System.out.println();

        double total = 0;
        String itens = "";
        String continuar = "S";

       
        while (continuar.equalsIgnoreCase("S")) {
            System.out.println("Digite o código do produto:");
            int codigo = Integer.parseInt(sc.nextLine());
            System.out.println("Digite a quantidade:");
            int quantidade = Integer.parseInt(sc.nextLine());

            if (codigo < 0 || codigo >= listaProdutos.qtde) {
                System.out.println("Produto não encontrado.");
            } else {
                Produto p = listaProdutos.lista[codigo];

               
               if   (quantidade > p.estoque) {
                    System.out.println("Estoque insuficiente. Temos apenas " + p.estoque);
                } else {
                    // 4) Calcular o subtotal e somar no total
                  double subtotal = p.preco * quantidade;
                    total = total + subtotal;
                    p.estoque = p.estoque - quantidade;
                    itens = itens + p.nome + " | quantidade: " + quantidade
        + " | valor unitário: R$ " + String.format("%.2f", p.preco)
        + " | subtotal: R$ " + String.format("%.2f", subtotal) + "\n";
                }
            }

            System.out.println("Quer adicionar outro produto? (S/N)");
            continuar = sc.nextLine();
        }

    
        System.out.println();
        System.out.println("ITENS COMPRADOS");
        System.out.println(itens);
        listaProdutos.salvar();
       System.out.println("TOTAL DA COMPRA: R$ " + String.format("%.2f", total));

       
    }
}
