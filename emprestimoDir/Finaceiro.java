import java.util.*;

public class Finaceiro {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    Emprestimo cliente = new Emprestimo();
    System.out.print("Nome: ");
    String nome = scan.nextLine();
    System.out.print("Renda: ");
    double renda = scan.nextDouble();

    cliente.setCliente(nome);
    cliente.setRenda(renda);

    System.out.println("calculaEmprestimo1: "+cliente.calculaEmprestimo());
    System.out.println("calculaEmprestimo2: "+cliente.calculaEmprestimo(10));
    System.out.println("calculaEmprestimo3: "+cliente.calculaEmprestimo(10.0));
  }
}
