package Menus;

import java.util.Scanner;

import ControleEstoque.ControleEstoque;
import Menus.Screen.Screen;
import cliente.CadCliente;

public class MenuAdm {

    public void menuAdm() {

        Screen Screen = new Screen();
        ControleEstoque ce = new ControleEstoque();
        CadCliente cc = new CadCliente();

        Screen.clear();

        Scanner sc = new Scanner(System.in);
        int op;

        System.out.println("OLA (nome do adm) SEJA BEM VINDO");
        System.out.println("==================================");
        System.out.println("O QUE VAMOS FAZER HOJE?/n");

        System.out.println("ACESSAR PRODUTOS - 1  ACESSAR CLIENTES - 2");
        op = Integer.parseInt(sc.nextLine());

        if (op == 1) {
            ce.menu();
        } else if (op == 2) {
            cc.menu();
        }

    }

}
