package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Produto;

public class ProdutoTest15 {
    // Exercício 15
    public static void main(String[] args) {
        Produto produto01 = new Produto();
        produto01.nome = "Mouse";
        produto01.preco = 100;
        produto01.quantidade = 5;

        Produto produto02 = new Produto();
        produto02.nome = "Notebook";
        produto02.preco = 2500;
        produto02.quantidade = 2;

        System.out.println(produto01.verificarCategoria());
        System.out.println(produto02.verificarCategoria());
    }
}
