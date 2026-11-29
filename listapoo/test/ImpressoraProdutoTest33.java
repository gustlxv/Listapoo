package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.ImpressoraProduto;
import flamingo.aprendendo.listapoo.dominio.Produto;

public class ImpressoraProdutoTest33 {
    // Exercício 33
    public static void main(String[] args) {
        Produto produto01 = new Produto();
        produto01.nome = "Mouse";
        produto01.preco = 100;
        produto01.quantidade = 5;

        Produto produto02 = new Produto();
        produto02.nome = "Teclado";
        produto02.preco = 200;
        produto02.quantidade = 3;

        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto01);
        impressora.imprime(produto02);
    }
}
