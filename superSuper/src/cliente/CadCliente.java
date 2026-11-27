package cliente;

import Menus.MenuAdm;
import java.util.Scanner; // MUDEI: import novo

public class CadCliente {

    ListaClientes lista;

    public CadCliente() {
        lista = new ListaClientes();
        lista.carregarDados();
    }

    public void menu() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("CADASTRO DE CLIENTES");
            System.out.println("====================");
            System.out.println("0) VOLTAR/SAIR");
            System.out.println("1) LISTAR");
            System.out.println("2) CADASTRAR");
            System.out.println("3) REMOVER");
            System.out.println("4) ALTERAR");

            int op = Integer.parseInt(sc.nextLine());

            if (op == 0) {
                MenuAdm menuAdm = new MenuAdm(); // MUDEI: cria o menu do adm
                menuAdm.menuAdm();               // MUDEI: chama o menu do adm
                return;
            }

            if (op == 1) {
                listar();
            }

            if (op == 2) {
                lista.cadastrar(sc);
            }

            if (op == 3) {
                lista.remover(sc);
            }

            if (op == 4) {
                lista.alterar(sc);
            }

            System.out.println();
            System.out.println("Pressione ENTER para continuar.");
            sc.nextLine();
        }
    }

    public void listar() {
        lista.imprime();
    }
}