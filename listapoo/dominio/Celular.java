package flamingo.aprendendo.listapoo.dominio;

public class Celular {
    public String marca;
    public String modelo;
    public short armazenamento;
    public double preco;

    public boolean isPremium() {
        return preco >= 4000;
    }
}
