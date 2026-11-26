import cliente.CadCliente;
import csv.Csv;
import produto.Produto;

public class exemplo {

    String caminhoArquivo = "./src/csv/produto.csv";
    Produto lista2[];
    int qte;

    public exemplo() {
        lista2 = new Produto[100];
        qte = 0;
        carregarDados();
    }

    Csv csv = new Csv();

    public void adiciona(Produto p) {
        lista2[qte] = p;
        qte++;
    }

    public void salvar() {
        Produto prods[] = new Produto[qte];
        for (int i = 0; i < qte; i++) {
            prods[i] = lista2[i];
        }
        csv.salva(prods, caminhoArquivo);
    }

    public void carregarDados() {
        Produto[] prods = csv.ler(caminhoArquivo, Produto.class);
        for (int i = 0; i < prods.length; i++) {
            lista2[i] = prods[i];
        }
        qte = prods.length;
    }

    public static void main(String[] args) throws Exception {

        // aqui sera onde chamaremos a class principal

        exemplo newMenu = new exemplo();
        // Aqui sera o metodo para chamar a função e cadastro dos clientes
        CadCliente cadCliente = new CadCliente();
        cadCliente.menu();

        Produto lista = new Produto("1", "arroz", "100", "12", "25/10");
        Produto p = new Produto("2", "arroz", "100", "12", "25/10");

        newMenu.adiciona(lista);
        newMenu.salvar();

    }
}
