import java.util.*;

public class MainAluno {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    int matricula;
    String nome, cpf, endereco;
    System.out.printf("Aluno 1: \nMatricula: ");
    matricula = scan.nextInt();
    scan.nextLine();
    System.out.print("Nome: ");
    nome = scan.nextLine();
    System.out.print("CPF: ");
    cpf = scan.nextLine();
    System.out.printf("Endereco: ");
    endereco = scan.nextLine();

    Aluno a1 = new Aluno(matricula,nome,cpf,endereco);

    System.out.printf("Aluno 2: \nMatricula: ");
    matricula = scan.nextInt();
    scan.nextLine();
    System.out.print("Nome: ");
    nome = scan.nextLine();
    System.out.print("CPF: ");
    cpf = scan.nextLine();
    System.out.printf("Endereco: ");
    endereco = scan.nextLine();

    Aluno a2 = new Aluno(matricula,nome,cpf,endereco);

    System.out.println("Aluno 1: " + a1.toString());
    System.out.println("Aluno 2: " + a2.toString());
  }
}
