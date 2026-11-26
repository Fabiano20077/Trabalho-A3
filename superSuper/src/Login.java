import java.util.Scanner;

import ControleEstoque.ControleEstoque;
import cliente.CadCliente;

public class Login {

    public void realizarLogin() {

        Scanner sc = new Scanner(System.in);
        CadCliente cc = new CadCliente();
        ControleEstoque ce = new ControleEstoque();

        System.out.println("que tu é? (adm/usuario)");
        String nome = sc.next();

        if (nome == "adm") {
            cc.menu();
        } else if (nome == "usuario") {
            ce.menu();
        }

    }
}
