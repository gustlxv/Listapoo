package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.ContaBancaria;

public class ContaBancariaTest36 {
    // Exercício 36
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        conta01.titular = "Ana";
        conta01.numeroConta = "123";
        conta01.saldo = 500;

        System.out.println(conta01.saldo);

        conta01.depositar(100);

        System.out.println(conta01.saldo);
    }
}
