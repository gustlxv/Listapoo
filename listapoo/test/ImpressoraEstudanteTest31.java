package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Estudante;
import flamingo.aprendendo.listapoo.dominio.ImpressoraEstudante;

public class ImpressoraEstudanteTest31 {
    // Exercício 31
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        estudante01.nome = "Ana";
        estudante01.idade = 20;
        estudante01.sexo = 'F';

        Estudante estudante02 = new Estudante();
        estudante02.nome = "João";
        estudante02.idade = 21;
        estudante02.sexo = 'M';

        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante01);
        impressora.imprime(estudante02);
    }
}
