package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.ContaBancaria;

public class ContaBancariaTest17 {
    // Exercício 17
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        conta01.titular = "Ana";
        conta01.numeroConta = "123";
        conta01.saldo = 500;

        System.out.println(conta01.temSaldo());
    }
}
