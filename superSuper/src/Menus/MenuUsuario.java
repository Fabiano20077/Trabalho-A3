package Menus;

import RealizarComprar.Comprar;
import java.util.Scanner;

public class MenuUsuario {

    public void menuUsuario() {

        Scanner sc = new Scanner(System.in);
        Comprar comprar = new Comprar();
        int op;

        do {
            System.out.println("\nMENU DO USUARIO");
            System.out.println("===============");
            System.out.println("0) SAIR");
            System.out.println("1) REALIZAR COMPRA");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            if (op == 1) {
                comprar.realizar();
            }
        } while (op != 0);
    }
}