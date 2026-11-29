package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Animal;

public class AnimalTest {
    public static void main(String[] args) {
        Animal animal01 = new Animal();
        Animal animal02 = new Animal();

        animal01.nome = "Ruck";
        animal01.especie = "Cachorro";
        animal01.idade= 2;

        animal02.nome = "Brabox";
        animal02.especie = "Cachorro";
        animal02.idade= 5;

        System.out.printf("""
                Animal 01
                ------------------
                Nome: %s
                Especie: %s
                Idade: %d
                
                Animal 02
                ------------------
                Nome: %s
                Especie: %s
                Idade: %d
                """, animal01.nome, animal01.especie, animal01.idade,animal02.nome, animal02.especie, animal02.idade);
    }
}
