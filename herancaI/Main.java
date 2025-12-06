import java.util.*;

public class Main {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    Fornecedor f = new Fornecedor("a","casaDoKrai","1234",5.0,10.0);
    System.out.print(f.obterSaldo());
  }
}
