package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Professor;

public class Professortest {
    public static void main(String[] args) {
        Professor professor = new Professor();

        professor.nome = "Gustavo";
        professor.idade = 20;
        professor.disciplina = "ADS";
        professor.salario = 2000.000;

        System.out.println("Nome: " + professor.nome);
        System.out.println("Idade: " + professor.idade);
        System.out.println("Disciplina: " + professor.disciplina);
        System.out.println("Salário: " + professor.salario);
    }
}
