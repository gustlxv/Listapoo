package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Aluno;

public class Alunotest {
    public static void main(String[] args) {
        Aluno aluno01 = new Aluno();
        Aluno aluno02 = new Aluno();
        Aluno aluno03 = new Aluno();

        aluno01.nome = "Gustavo";
        aluno01.nota1 = 10;
        aluno01.nota2 = 2;
        double media = aluno01.calcularMedia();
        String isAprovado = aluno01.isAprovado() ? "Aprovado" : "Reprovado";
        String situacao01 = aluno01.getSituacao();

        aluno02.nome = "Yasmin";
        aluno02.nota1 = 10;
        aluno02.nota2 = 10;
        double media2 = aluno02.calcularMedia();
        String isAprovado2 = aluno02.isAprovado() ? "Aprovado" : "Reprovado";
        String situacao02 = aluno02.getSituacao();

        aluno03.nome = "Maduh";
        aluno03.nota1 = 2;
        aluno03.nota2 = 6;
        double media3 = aluno03.calcularMedia();
        String isAprovado3 = aluno03.isAprovado() ? "Aprovado" : "Reprovado";
        String situacao03 = aluno03.getSituacao();

        System.out.println("Aluno 01 aprovado? " + isAprovado);
        System.out.println("Aluno 02 aprovado? " + isAprovado2);
        System.out.println("Aluno 03 aprovado? " + isAprovado3);

        System.out.printf("""
                Aluno01
                -----------------
                Nome: %s
                Nota01: %.1f
                Nota02: %.1f
                Média: %.1f
                Situação: %s
                -----------------
                Aluno02
                -----------------
                Nome: %s
                Nota01: %.1f
                Nota02: %.1f
                Média: %.1f
                Situação: %s
                -----------------
                Aluno03
                -----------------
                Nome: %s
                Nota01: %.1f
                Nota02: %.1f
                Média: %.1f
                Situação: %s
                """, aluno01.nome, aluno01.nota1, aluno01.nota2, media, situacao01,aluno02.nome, aluno02.nota1, aluno02.nota2, media2, situacao02,aluno03.nome, aluno03.nota1, aluno03.nota2, media3, situacao03);


    }
}
