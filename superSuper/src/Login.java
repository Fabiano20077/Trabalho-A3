import java.util.Scanner;

import ControleEstoque.ControleEstoque;
import Menus.MenuAdm;
import cliente.CadCliente;

public class Login {

    int nome;

    public void realizarLogin() {

        Scanner sc = new Scanner(System.in);
        MenuAdm adm = new MenuAdm();

        System.out.println("que tu é? (adm = 1/usuario = 2)");
        nome = sc.nextInt();

        if (nome == 1) {
            adm.menuAdm();
        } else if (nome == 2) {
            
        }

    }
}
