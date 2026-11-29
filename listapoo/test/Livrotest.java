package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Livro;

public class Livrotest {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.autor = "Gugas";
        livro1.titulo = "Aventuras do Gugas";
        livro1.numeroPaginas = 267;
        livro1.preco= 29.90;


        livro2.autor = "Gugas";
        livro2.titulo = "Aventuras do Gugas 2";
        livro2.numeroPaginas = 452;
        livro2.preco= 56.90;

        System.out.printf("""
                Livro 01
                -------------------
                Autor: %s
                Titulo: %s
                Numero De Paginas: %d
                Preço: %.2f
                
                --------------------------
                Livro 02
                --------------------------
                Autor: %s
                Titulo: %s
                Numero De Paginas: %d
                Preço: %.2f
                
                """,livro1.autor, livro1.titulo, livro1.numeroPaginas, livro1.preco, livro2.autor, livro2.titulo, livro2.numeroPaginas, livro2.preco);
    }
}
