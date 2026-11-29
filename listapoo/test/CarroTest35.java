package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Carro;

public class CarroTest35 {
    // Exercício 35
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.nome = "Civic";
        carro01.modelo = "EX";
        carro01.ano = 1999;
        carro01.velocidadeAtual = 75;

        Carro carro02 = new Carro();
        carro02.nome = "Civic";
        carro02.modelo = "EX";
        carro02.ano = 1999;
        carro02.velocidadeAtual = 100;

        carro01.imprimirMulta(80);
        carro02.imprimirMulta(80);
    }
}
