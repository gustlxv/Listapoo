package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Carro;
import flamingo.aprendendo.listapoo.dominio.Oficina;

public class OficinaTest47 {
    // Exercício 47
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

        System.out.println(carro01.velocidadeAtual);
        System.out.println(carro02.velocidadeAtual);

        Oficina oficina = new Oficina();
        oficina.trocarVelocidades(carro01, carro02);

        System.out.println(carro01.velocidadeAtual);
        System.out.println(carro02.velocidadeAtual);
    }
}
