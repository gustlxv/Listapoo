package flamingo.aprendendo.listapoo.test;

import flamingo.aprendendo.listapoo.dominio.Funcionario;

public class FuncionarioTest28 {
    // Exercício 28
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.nome = "Carlos";
        funcionario.salario = 3000;

        System.out.println(funcionario.calcularBonus(10));
    }
}
