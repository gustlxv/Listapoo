package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.CadastroCarro;
import flamingo.aprendendo.listapoo.dominio.Carro;
import flamingo.aprendendo.listapoo.dominio.ImpressoraCarro;

public class CadastroCarroTest42 {
    // Exercício 42
    public static void main(String[] args) {
        Carro carro01 = new Carro();

        Carro carro02 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro01, "Civic", "EX", 1999, 75);
        cadastro.cadastrar(carro02, "Corolla", "XEi", 2020, 100);
        ImpressoraCarro impressora = new ImpressoraCarro();

        impressora.imprime(carro01);
        impressora.imprime(carro02);
    }
}
