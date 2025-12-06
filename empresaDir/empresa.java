import java.util.*;

public class empresa {

  private static Funcionario get_funcionario(){
    Scanner scan = new Scanner(System.in);
    Funcionario f = new Funcionario();
    System.out.print("Nome: ");
    f.nome = scan.nextLine();
    System.out.print("Horas trabalhadas: ");
    f.horasTrabalhadas = scan.nextDouble();
    System.out.print("Valor da hora: ");
    f.valorHora = scan.nextDouble();
    return f;
  }

  public static void main(String[] args) {
    Funcionario f1 = get_funcionario();
    Funcionario f2 = get_funcionario();
    Funcionario f3 = get_funcionario();

    System.out.printf("Salário final(funcionário 1): %.2f\n", f1.salarioFinal());
    System.out.printf("Salário final(funcionário 2): %.2f\n", f2.salarioFinal());
    System.out.printf("Salário final(funcionário 3): %.2f\n", f3.salarioFinal());
  }
}

