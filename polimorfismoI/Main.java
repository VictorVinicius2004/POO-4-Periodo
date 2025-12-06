import java.util.*;

public class Main
{
  public static void main(String[] args)
  {
    Scanner scan = new Scanner(System.in);
    ContaPoupanca cp = new ContaPoupanca(10,
                                         new Pessoa("Jairo",1234,"Avenida Brasil","MG - 12.345.678"),
                                         1,
                                         100.0);

    ContaEspecial ce = new ContaEspecial(1000.0,
                                         new Pessoa("Maria",4321,"Avenida Montero Lobato","MG - 87.654.321"),
                                         2,
                                         1000.0);
  }
}
