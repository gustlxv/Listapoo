package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Livro;

public class LivroTest18 {
    // Exercício 18
    public static void main(String[] args) {
        Livro livro01 = new Livro();
        livro01.titulo = "Java básico";
        livro01.autor = "Carlos";
        livro01.numeroPaginas = 250;
        livro01.preco = 60;

        Livro livro02 = new Livro();
        livro02.titulo = "Java básico";
        livro02.autor = "Carlos";
        livro02.numeroPaginas = 400;
        livro02.preco = 60;

        System.out.println(livro01.verificarTamanho());
        System.out.println(livro02.verificarTamanho());
    }
}
