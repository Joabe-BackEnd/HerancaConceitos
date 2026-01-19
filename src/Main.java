import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Loja loja = new Loja();

        System.out.println("Gerencie os itens da loja:");
        loja.gerenciarLoja(scan);

    }
}
