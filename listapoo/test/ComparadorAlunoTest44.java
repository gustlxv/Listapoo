package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Aluno;
import flamingo.aprendendo.listapoo.dominio.ComparadorAluno;

public class ComparadorAlunoTest44 {
    // Exercício 44
    public static void main(String[] args) {
        Aluno aluno01 = new Aluno();
        aluno01.nome = "Ana";
        aluno01.nota1 = 8;
        aluno01.nota2 = 6;

        Aluno aluno02 = new Aluno();
        aluno02.nome = "João";
        aluno02.nota1 = 9;
        aluno02.nota2 = 10;

        ComparadorAluno comparador = new ComparadorAluno();
        Aluno maiorMedia = comparador.retornarAlunoComMaiorMedia(aluno01, aluno02);

        System.out.println(maiorMedia.nome);
    }
}
