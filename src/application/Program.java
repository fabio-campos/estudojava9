package application;

import entinities.Funcionarios;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[]ar){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Funcionarios funcionario1 = new Funcionarios();
        double porcentagemAumento;

        System.out.println("Por favor insira o nome, salário, e imposto do novo funcionario: ");
        System.out.print("Nome: ");
        funcionario1.nome = sc.nextLine();
        System.out.print("Salário: ");
        funcionario1.salarioBruto = sc.nextDouble();
        System.out.print("Imposto: ");
        funcionario1.imposto = sc.nextDouble();

        System.out.printf("Dados do funcionario: %s, $ %.2f%n", funcionario1.nome, funcionario1.salarioLiquido());

        System.out.printf("Insira a porcentagem que deseja dar de aumento pro colaborador %s%n", funcionario1.nome);
        porcentagemAumento = sc.nextDouble();
        funcionario1.aumentoSalarial(porcentagemAumento);

        System.out.printf("Dados do funcionario atualizados: %s, $ %.2f", funcionario1.nome, funcionario1.salarioLiquido());

        sc.close();
    }
}