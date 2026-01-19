import com.produtos.www.*;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Loja{
    private Produtos[] produtos;
    private int tamanho;
    private boolean primeiraVez = true;
    private List<Produtos> listaDeProdutosComprados;
    private int tamanhoComprados;

    final int VALOR_PRE_ESCOLHA = 0;

    public Loja() {
        this.produtos = new Produtos[10];
        this.tamanho = 0;
        this.listaDeProdutosComprados = new ArrayList<>();
        this.tamanhoComprados = 0;
    }

    public Produtos[] getProdutos() {
        return produtos;
    }

    public void gerenciarLoja(Scanner scan){
        int escolha = VALOR_PRE_ESCOLHA;
        while (escolha < 1 || escolha > 4){
            System.out.println("Digite");
            System.out.println("1: para adicionar um produto");
            System.out.println("2: para remover um produto");
            System.out.println("3: para abrir lista de produtos registrados");
            System.out.println("4: para ir a loja");
            try {
                escolha = scan.nextInt();
                switch (escolha){
                    case 1:
                        produtosParaAdicionar(scan);
                        break;
                    case 2:
                        removerProduto(scan);
                        break;
                    case 3:
                        imprimirListaComIndices(scan);
                        gerenciarLoja(scan);
                        break;
                    case 4:
                        irALoja(scan);
                        break;
                }
                if (escolha < 1 || escolha > 4){
                    System.out.println("Entre com um número de 1 a 4");
                }
            } catch (InputMismatchException e) {
                System.out.println("Apenas números são válidos como entrada");
                scan.nextLine();
            }
        }
    }

    private void removerProduto(Scanner scan) {
        int escolha = VALOR_PRE_ESCOLHA;
        while (escolha < 1 || escolha > 3){
            System.out.println("Digite");
            System.out.println("1: para ver lista de produtos");
            System.out.println("2: remover o produto através do índice");
            System.out.println("3: voltar ao menu de gerência");
            try {
                escolha = scan.nextInt();
                switch (escolha){
                    case 1:
                        imprimirListaComIndices(scan);
                        removerProduto(scan);
                        break;
                    case 2:
                        removerProdutoPorIndice(scan);
                        removerProduto(scan);
                        break;
                    case 3:
                        gerenciarLoja(scan);
                        break;
                }
            }catch (InputMismatchException e){
                System.out.println("Apenas números são válidos como entrada");
                scan.nextLine();
            }
        }
    }

    private void removerProdutoPorIndice(Scanner scan) {
        if(this.tamanho == 0){
            System.out.println("Lista vazia, não há produtos para remover");
            removerProduto(scan);
        }
        System.out.println("Entre com o índice do produto que deseja remover");
        try{
            int index = scan.nextInt();
            if (index >= 0 && index <= this.tamanho){
                for (int i = index; i < this.tamanho-1; i++) {
                    this.produtos[i] = this.produtos[i+1];
                }
                this.produtos[this.tamanho-1] = null;
                this.tamanho--;
                System.out.println("Produto removido.");
                gerenciarLoja(scan);
            } else {
                System.out.println("Indice inválido, tente novamente");
            }
        }catch (InputMismatchException e){
            System.out.println("Apenas números são válidos como entrada");
            scan.nextLine();
        }
    }

    private void imprimirListaComIndices(Scanner scan){
        int index = 0;
        if (tamanho != 0){
            for (Produtos p: this.produtos){
                System.out.println("Produto de índice " + index);
                index++;
                System.out.println(p);
                if (index == this.tamanho){
                    break;
                }
            }
        }else {
            System.out.println("Lista de produtos vazia.");
        }
    }

    private void imprimirCatalogoComIndices(Scanner scan){
        int index = 0;
        for (Produtos p: this.produtos){
            System.out.println("Produto de índice " + index);
            index++;
            System.out.println(p);
            if (index == this.tamanho){
                break;
            }
        }
        irALoja(scan);
    }

    private void produtosParaAdicionar(Scanner scan) {
        int escolha = VALOR_PRE_ESCOLHA;
        while (escolha < 1 || escolha > 6){
            System.out.println("Digite");
            System.out.println("1: para adicionar um celular");
            System.out.println("2: para adiconar um radio");
            System.out.println("3: para adicionar um tablet");
            System.out.println("4: para adicionar uma televisão");
            System.out.println("5: para adicionar um videogame");
            System.out.println("6: para voltar ao menu de gerência");
            try {
                escolha = scan.nextInt();
                scan.nextLine();
                switch (escolha){
                    case 1:
                        adicionarCelular(scan);
                        break;
                    case 2:
                        adicionarRadio(scan);
                        break;
                    case 3:
                        adicionarTablet(scan);
                        break;
                    case 4:
                        adicionarTelevisao(scan);
                        break;
                    case 5:
                        adicionarVideoGame(scan);
                        break;
                    case 6:
                        gerenciarLoja(scan);
                        break;
                }
                if (escolha < 1 || escolha > 6){
                    System.out.println("Entre com um número de 1 a 6");
                }
            }catch (InputMismatchException e){
                System.out.println("Apenas números são válidos como entrada");
                scan.nextLine();
            }
        }
    }

    private void aumentarCapacidade(){
        if (this.produtos.length == tamanho){
            Produtos[] produtosNovo = new Produtos[(this.produtos.length*3)];
            for (int i = 0; i < this.produtos.length; i++) {
                produtosNovo[i] = this.produtos[i];
            }
            this.produtos = produtosNovo;
        }
    }

    private void adicionarProduto(Produtos p){
        aumentarCapacidade();
        this.produtos[tamanho] = p;
        tamanho++;
    }

    private void adicionarCelular(Scanner scan){
        System.out.println("Nome do celular:");
        String nomeDoCel = scan.nextLine();
        System.out.println("Tipo do processador:");
        String tipoProcessador = scan.nextLine();
        System.out.println("Quantidade de memória:");
        int quantidadeMemoria = scan.nextInt();
        scan.nextLine();
        System.out.println("Cor:");
        String cor= scan.nextLine();
        System.out.println("Preço:");
        double preco = scan.nextDouble();
        Celular cel = new Celular(nomeDoCel,preco,cor,quantidadeMemoria,tipoProcessador);
        adicionarProduto(cel);
        confirmarAdicao(cel, scan);
    }

    private void adicionarRadio(Scanner scan){
        System.out.println("Nome do radio");
        String nomeDoRadio = scan.nextLine();
        System.out.println("Cor");
        String cor = scan.nextLine();
        System.out.println("Frequência em heartz");
        int frequencia = scan.nextInt();
        System.out.println("Preço");
        double preco = scan.nextDouble();
        Radio radio = new Radio(nomeDoRadio,preco,cor,frequencia);
        adicionarProduto(radio);
        confirmarAdicao(radio, scan);
    }

    private void adicionarTablet(Scanner scan){
        System.out.println("Nome do tablet:");
        String nomeDoRadio = scan.nextLine();
        System.out.println("Modelo:");
        String modelo = scan.nextLine();
        System.out.println("Cor:");
        String cor = scan.nextLine();
        System.out.println("Preço:");
        double preco = scan.nextDouble();
        Tablet tablet = new Tablet(nomeDoRadio,preco,cor,modelo);
        adicionarProduto(tablet);
        confirmarAdicao(tablet, scan);
    }

    private void adicionarTelevisao(Scanner scan){
        System.out.println("Nome da Tv:");
        String nomeDaTv = scan.nextLine();
        System.out.println("cor:");
        String cor = scan.nextLine();
        System.out.println("Polegadas:");
        int polegadas = scan.nextInt();
        scan.nextLine();
        System.out.println("É smart?");
        boolean smart = eOuNaoProdutosComBoolean(scan);
        System.out.println("Preço:");
        double preco = scan.nextDouble();
        Televisao tv = new Televisao(nomeDaTv,preco,cor, polegadas, smart);
        adicionarProduto(tv);
        confirmarAdicao(tv, scan);
    }

    private void adicionarVideoGame(Scanner scan){
        System.out.println("Nome do video game:");
        String nome = scan.nextLine();
        System.out.println("Cor:");
        String cor = scan.nextLine();
        System.out.println("Modelo");
        String modelo = scan.nextLine();
        System.out.println("É bloqueado?");
        boolean bloqueado = eOuNaoProdutosComBoolean(scan);
        System.out.println("Preço");
        double preco = scan.nextDouble();
        VideoGame videoGame = new VideoGame(nome,preco,cor,modelo,bloqueado);
        adicionarProduto(videoGame);
        confirmarAdicao(videoGame, scan);
    }

    private boolean eOuNaoProdutosComBoolean(Scanner scan) {
        int escolha = VALOR_PRE_ESCOLHA;
        while (escolhaErradaEOuNao(escolha)){
            System.out.println("Digite");
            System.out.println("1: para sim");
            System.out.println("2: para não");
            try{
                escolha = scan.nextInt();
                if (escolha == 1){
                    return true;
                }else if (escolha == 2){
                    return false;
                }else {
                    System.out.println("Entre com 1 ou 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("Apenas números são válidos como entrada");
                scan.nextLine();
            }
        }
        return false;
    }

    private boolean escolhaErradaEOuNao(int escolha){
        return escolha !=1 && escolha !=2;
    }

    public void irALoja(Scanner scan){
        if (primeiraVez){
            System.out.println("Bem-vindos à nossa loja! Como podemos ajudar?");
            primeiraVez = false;
        }
        int escolha = VALOR_PRE_ESCOLHA;
        while (escolha < 1 || escolha > 4){
            System.out.println("Digite");
            System.out.println("1: para ver o catálogo de itens");
            System.out.println("2: para comprar um item");
            System.out.println("3: para ir ao centro de gerência(somente funcionários)");
            System.out.println("4: para finalizar as compras");
            try {
                escolha = scan.nextInt();
                switch (escolha){
                    case 1:
                        imprimirListaComIndices(scan);
                        irALoja(scan);
                        break;
                    case 2:
                        comprarUmItemPorIndice(scan);
                        break;
                    case 3:
                        voltarAGerencia(scan);
                        break;
                    case 4:
                        imprimirListaDeCompras(scan);
                        break;
                }
                if (escolha < 1 || escolha > 4){
                    System.out.println("Entre com um número de 1 a 4");
                }
            }catch (InputMismatchException e){
                System.out.println("Apenas números são válidos como entrada");
            }
        }
    }

    private void imprimirListaDeCompras(Scanner scan) {
        double precoTotal = 0;
        if (this.tamanho == 0){
            System.out.println("Na próxima vez, compre alguma coisa!");
        }else {
            System.out.println("Lista de produtos comprados!");
            for (Produtos p: this.listaDeProdutosComprados){
                System.out.println(p);
                precoTotal += p.getPreco();
            }
            System.out.println("Preço total: R$"+precoTotal);
        }
    }

    private void comprarUmItemPorIndice(Scanner scan){
        if (this.tamanho == 0){
            System.out.println("Lista vazia, não há produtos para comprar!");
            irALoja(scan);
        }
        System.out.println("Entre com o índice do produto que deseja comprar");
        int index = scan.nextInt();
        scan.nextLine();
        try{
            if (index >= 0 && index < this.tamanho){
                confirmarCompra(index,scan);
            } else {
                System.out.println("Indice inválido, tente novamente");
                irALoja(scan);
            }
        }catch (InputMismatchException e){
            System.out.println("Apenas números são válidos como entrada");
            scan.nextLine();
            irALoja(scan);
        }
    }

    private void confirmarCompra(int index, Scanner scan){
        int escolha = VALOR_PRE_ESCOLHA;
        while (escolha <1 || escolha >2){
            System.out.println("Deseja confirmar a compra de R$"+ this.produtos[index].getPreco()+"?");
            System.out.println("Digite");
            System.out.println("1: para confirmar");
            System.out.println("2: para cancelar");
            try {
                if (scan.hasNextInt()) {
                    escolha = scan.nextInt();
                    scan.nextLine();

                    if (escolha == 1) {
                        this.listaDeProdutosComprados.add(this.produtos[index]);

                        for (int i = index; i < this.tamanho - 1; i++) {
                            this.produtos[i] = this.produtos[i+1];
                        }
                        this.produtos[this.tamanho-1] = null;
                        this.tamanho--;

                        System.out.println("Produto comprado.");
                        irALoja(scan);
                    } else if (escolha == 2) {
                        System.out.println("Compra cancelada!");
                        irALoja(scan);
                    }
                } else {
                    System.out.println("Entrada inválida.");
                    scan.nextLine(); // Consome lixo
                }
            }catch (InputMismatchException e){
                System.out.println("Apenas números são válidos como entrada");
                scan.nextLine();
            }
        }
    }

    private boolean senhaDosFuncionarios(int senha){
        if (senha == 334422){
            return true;
        }
        else {
            return false;
        }
    }

    private void voltarAGerencia(Scanner scan){
        System.out.println("Entre com a senha: ");
        try{
            int senha = scan.nextInt();
            if (senhaDosFuncionarios(senha)){
                scan.nextLine();
                gerenciarLoja(scan);
            }else {
                System.out.println("Senha incorreta! Acesso negado.");
                scan.nextLine();
                irALoja(scan);
            }
        }catch (InputMismatchException e){
            System.out.println("Apenas números são válidos como entrada");
            scan.nextLine();
            irALoja(scan);
        }
    }

    private void confirmarAdicao(Produtos p, Scanner scan){
        System.out.println(p.getNome() + " foi adicionado à lista de produtos.");
        gerenciarLoja(scan);
    }
}
