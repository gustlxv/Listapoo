package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Aluno;
import flamingo.aprendendo.listapoo.dominio.Secretaria;

public class SecretariaTest49 {
    // Exercício 49
    public static void main(String[] args) {
        Aluno aluno01 = new Aluno();
        aluno01.nome = "Ana";
        aluno01.nota1 = 3;
        aluno01.nota2 = 4;

        System.out.println(aluno01.getSituacao());

        Secretaria secretaria = new Secretaria();
        secretaria.atualizarAluno(aluno01, 8, 9);

        System.out.println(aluno01.getSituacao());
    }
}
