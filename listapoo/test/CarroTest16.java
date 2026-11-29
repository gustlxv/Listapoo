package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Carro;

public class CarroTest16 {
    // Exercício 16
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.nome = "Civic";
        carro01.modelo = "EX";
        carro01.ano = 1999;
        carro01.velocidadeAtual = 75;

        Carro carro02 = new Carro();
        carro02.nome = "Civic";
        carro02.modelo = "EX";
        carro02.ano = 2020;
        carro02.velocidadeAtual = 75;

        System.out.println(carro01.verificarIdadeDoCarro());
        System.out.println(carro02.verificarIdadeDoCarro());
    }
}
