package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.CadastroProduto;
import flamingo.aprendendo.listapoo.dominio.ImpressoraProduto;
import flamingo.aprendendo.listapoo.dominio.Produto;

public class CadastroProdutoTest43 {
    // Exercício 43
    public static void main(String[] args) {
        Produto produto01 = new Produto();

        Produto produto02 = new Produto();

        CadastroProduto cadastro = new CadastroProduto();
        cadastro.cadastrar(produto01, "Mouse", 100, 5);
        cadastro.cadastrar(produto02, "Teclado", 200, 3);
        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto01);
        impressora.imprime(produto02);
    }
}
