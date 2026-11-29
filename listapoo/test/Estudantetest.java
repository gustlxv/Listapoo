package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Estudante;

public class Estudantetest {
    public static void main(String[] args) {
        Estudante estudante = new Estudante();

        estudante.nome = "Gustavo";
        estudante.idade = 20;
        estudante.sexo= "M";

        System.out.printf("""
                Nome do estudante: %s
                Idade do estudante: %s
                Sexo do estudante: %s
                """, estudante.nome, estudante.idade, estudante.sexo);
    }
}
