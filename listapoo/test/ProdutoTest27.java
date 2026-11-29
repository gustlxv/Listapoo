package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Produto;

public class ProdutoTest27 {
    // Exercício 27
    public static void main(String[] args) {
        Produto produto01 = new Produto();
        produto01.nome = "Mouse";
        produto01.preco = 100;
        produto01.quantidade = 5;

        System.out.println(produto01.calcularFrete(20));
    }
}
