import Menus.MenuAdm;
import Menus.MenuUsuario;
import java.util.Scanner;

public class Login {

    int nome;

    public void realizarLogin() {

        Scanner sc = new Scanner(System.in);
        MenuAdm adm = new MenuAdm();
        MenuUsuario User = new MenuUsuario();

        System.out.println("Seja bem-vindo! Como deseja acessar o sistema?(adm = 1/usuario = 2)");
        nome = sc.nextInt();

        if (nome == 1) {
            adm.menuAdm();
        } else if (nome == 2) {
            User.menuUsuario();
        }

    }
}
