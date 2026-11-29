package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Banco;
import flamingo.aprendendo.listapoo.dominio.ContaBancaria;

public class BancoTest46 {
    // Exercício 46
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        conta01.titular = "Ana";
        conta01.numeroConta = "123";
        conta01.saldo = 500;

        ContaBancaria conta02 = new ContaBancaria();
        conta02.titular = "João";
        conta02.numeroConta = "456";
        conta02.saldo = 100;

        Banco banco = new Banco();
        banco.transferir(conta01, conta02, 200);

        System.out.println(conta01.saldo);
        System.out.println(conta02.saldo);
    }
}
