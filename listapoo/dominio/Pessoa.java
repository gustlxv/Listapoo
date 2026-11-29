package flamingo.aprendendo.listapoo.dominio;

public class Pessoa {
    public String nome;
    public int idade;

    public boolean isMaiorDeIdade(int idadeMinima) {
        return idade >= idadeMinima;
    }
}
