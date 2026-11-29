package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Aluno;

public class AlunoTest40 {
    // Exercício 40
    public static void main(String[] args) {
        Aluno aluno01 = new Aluno();
        aluno01.nome = "Ana";
        aluno01.nota1 = 8;
        aluno01.nota2 = 6;

        System.out.println(aluno01.calcularMedia());

        aluno01.atualizarNotas(9, 10);

        System.out.println(aluno01.calcularMedia());
    }
}
