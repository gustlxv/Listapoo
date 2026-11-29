package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.CadastroCarro;
import flamingo.aprendendo.listapoo.dominio.Carro;
import flamingo.aprendendo.listapoo.dominio.ImpressoraCarro;

public class SistemaTest50 {
    // Exercício 50
    public static void main(String[] args) {
        Carro carro01 = new Carro();

        Carro carro02 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro01, "Civic", "EX", 1999, 75);
        cadastro.cadastrar(carro02, "Corolla", "XEi", 2020, 100);
        ImpressoraCarro impressora = new ImpressoraCarro();

        impressora.imprimir(carro01, 80);
        impressora.imprimir(carro02, 80);
    }
}
