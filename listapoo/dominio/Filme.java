package flamingo.aprendendo.listapoo.dominio;

public class Filme {
    public String titulo;
    public String genero;
    public short duracaoMinutos;
    public String classificacaoIndicativa;

    public boolean isFilmeLongo() {
        return duracaoMinutos > 120;
    }
}
