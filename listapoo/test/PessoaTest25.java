package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Pessoa;

public class PessoaTest25 {
    // Exercício 25
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Ana";
        pessoa.idade = 20;

        System.out.println(pessoa.isMaiorDeIdade(18));
    }
}
