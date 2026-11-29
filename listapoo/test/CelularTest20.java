package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Celular;

public class CelularTest20 {
    // Exercício 20
    public static void main(String[] args) {
        Celular celular01 = new Celular();
        celular01.marca = "Samsung";
        celular01.modelo = "S25";
        celular01.armazenamento = 256;
        celular01.preco = 4500;

        Celular celular02 = new Celular();
        celular02.marca = "Samsung";
        celular02.modelo = "S25";
        celular02.armazenamento = 256;
        celular02.preco = 2000;

        System.out.println(celular01.isPremium());
        System.out.println(celular02.isPremium());
    }
}
