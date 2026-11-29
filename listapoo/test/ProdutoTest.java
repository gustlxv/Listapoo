package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Produto;

public class ProdutoTest {
    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Iphone";
        produto.preco= 6000;
        produto.quantidade= 1;


        System.out.println("Nome: " + produto.nome);
        System.out.println("Preço: " + produto.preco);
        System.out.println("Quantidade: " + produto.quantidade);
    }

}
