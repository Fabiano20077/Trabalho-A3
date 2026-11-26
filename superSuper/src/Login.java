import java.util.Scanner;

import ControleEstoque.ControleEstoque;
import cliente.CadCliente;

public class Login {

    int nome;

    public void realizarLogin() {

        Scanner sc = new Scanner(System.in);
        CadCliente cc = new CadCliente();
        ControleEstoque ce = new ControleEstoque();

        System.out.println("que tu é? (adm = 1/usuario = 2)");
        nome = sc.nextInt();

        if (nome == 1) {
            cc.menu();
        } else if (nome == 2) {
            ce.menu();
        }

    }
}
