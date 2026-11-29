package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Carro;

public class CarroTest38 {
    // Exercício 38
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.nome = "Civic";
        carro01.modelo = "EX";
        carro01.ano = 1999;
        carro01.velocidadeAtual = 75;

        System.out.println(carro01.velocidadeAtual);

        carro01.acelerar(20);

        System.out.println(carro01.velocidadeAtual);
    }
}
