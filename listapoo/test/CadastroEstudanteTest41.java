package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.CadastroEstudante;
import flamingo.aprendendo.listapoo.dominio.Estudante;
import flamingo.aprendendo.listapoo.dominio.ImpressoraEstudante;

public class CadastroEstudanteTest41 {
    // Exercício 41
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();

        Estudante estudante02 = new Estudante();

        CadastroEstudante cadastro = new CadastroEstudante();
        cadastro.cadastrar(estudante01, "Ana", 20, 'F');
        cadastro.cadastrar(estudante02, "João", 21, 'M');
        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante01);
        impressora.imprime(estudante02);
    }
}
