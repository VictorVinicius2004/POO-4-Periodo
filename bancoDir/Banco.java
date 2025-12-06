import java.util.*;

public class Banco {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    ContaCorrente usr = new ContaCorrente("victor",1);

    usr.cadastrarSenha(123);
    usr.creditar(123,100);
    System.out.println(usr.consultaSaldo(123));
  }
}
