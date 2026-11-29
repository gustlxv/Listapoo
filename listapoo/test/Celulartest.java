package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Celular;

public class Celulartest {
    public static void main(String[] args) {
        Celular celular = new Celular();

        celular.marca = "Iphone";
        celular.modelo = "15";
        celular.armazenamento = 256;
        celular.preco = 2000;

        System.out.printf("Celular %s %s com %dGB custa R$%.1f", celular.marca, celular.modelo, celular.armazenamento, celular.preco);

    }
}
