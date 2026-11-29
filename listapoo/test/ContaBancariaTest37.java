package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.ContaBancaria;

public class ContaBancariaTest37 {
    // Exercício 37
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        conta01.titular = "Ana";
        conta01.numeroConta = "123";
        conta01.saldo = 500;

        conta01.sacar(100);

        System.out.println(conta01.saldo);

        conta01.sacar(600);

        System.out.println(conta01.saldo);
    }
}
