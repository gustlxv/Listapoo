package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Carro;
import flamingo.aprendendo.listapoo.dominio.ImpressoraCarro;

public class ImpressoraCarroTest32 {
    // Exercício 32
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.nome = "Civic";
        carro01.modelo = "EX";
        carro01.ano = 1999;
        carro01.velocidadeAtual = 75;

        Carro carro02 = new Carro();
        carro02.nome = "Corolla";
        carro02.modelo = "XEi";
        carro02.ano = 2020;
        carro02.velocidadeAtual = 100;

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprime(carro01);
        impressora.imprime(carro02);
    }
}
