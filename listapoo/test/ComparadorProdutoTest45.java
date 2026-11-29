package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.ComparadorProduto;
import flamingo.aprendendo.listapoo.dominio.Produto;

public class ComparadorProdutoTest45 {
    // Exercício 45
    public static void main(String[] args) {
        Produto produto01 = new Produto();
        produto01.nome = "Mouse";
        produto01.preco = 100;
        produto01.quantidade = 5;

        Produto produto02 = new Produto();
        produto02.nome = "Notebook";
        produto02.preco = 2500;
        produto02.quantidade = 2;

        ComparadorProduto comparador = new ComparadorProduto();
        Produto maisCaro = comparador.retornarProdutoMaisCaro(produto01, produto02);

        System.out.println(maisCaro.nome);
    }
}
