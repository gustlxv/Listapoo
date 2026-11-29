package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Carro;

public class Carrotest {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        Carro carro02 = new Carro();


        carro01.nome= "Civic";
        carro01.modelo = "Honda";
        carro01.ano = 1999;

        carro02.nome= "Puro Sangue";
        carro02.modelo = "Honda";
        carro02.ano = 2024;


        System.out.println("Nome:  " + carro01.nome);
        System.out.println("Modelo: " + carro01.modelo);
        System.out.println("Ano:  " + carro01.ano);

        System.out.println("-----------------------------------------");

        System.out.println("Nome:  " + carro02.nome);
        System.out.println("Modelo: " + carro02.modelo);
        System.out.println("Ano:  " + carro02.ano);
    }
}
