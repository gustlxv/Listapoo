package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Termometro;

public class TermometroTest29 {
    // Exercício 29
    public static void main(String[] args) {
        Termometro termometro = new Termometro();
        termometro.temperaturaAtual = 38;

        System.out.println(termometro.passouDoLimite(37));
    }
}
