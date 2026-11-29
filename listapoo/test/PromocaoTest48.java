package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Produto;
import flamingo.aprendendo.listapoo.dominio.Promocao;

public class PromocaoTest48 {
    // Exercício 48
    public static void main(String[] args) {
        Produto produto01 = new Produto();
        produto01.nome = "Mouse";
        produto01.preco = 100;
        produto01.quantidade = 5;

        System.out.println(produto01.preco);

        Promocao promocao = new Promocao();
        promocao.aplicarDesconto(produto01, 10);

        System.out.println(produto01.preco);
    }
}
