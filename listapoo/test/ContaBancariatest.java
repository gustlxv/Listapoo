package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.ContaBancaria;

public class ContaBancariatest {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        conta.titular = "Gustavo";
        conta.numeroConta = "24 035 996 0210";
        conta.saldo= 2500;

        System.out.printf("""
                Titular: %s
                Numero da conta: %s
                Saldo: %.2f
                """, conta.titular,conta.numeroConta, conta.saldo);
    }
}
