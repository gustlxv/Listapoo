package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Filme;

public class FilmeTest19 {
    // Exercício 19
    public static void main(String[] args) {
        Filme filme01 = new Filme();
        filme01.titulo = "Interestelar";
        filme01.genero = "Ficção científica";
        filme01.duracaoMinutos = 169;
        filme01.classificacaoIndicativa = "10";

        System.out.println(filme01.isFilmeLongo());
    }
}
