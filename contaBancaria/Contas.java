import java.util.*;

public class Contas {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    Pessoa p = new Pessoa("Jubiscreudo","12345678909","cafundé do Judas", "988081213",1200.00);
    ContaBancaria conta = new ContaBancaria(p,123,100.0);

    System.out.println(conta.getCliente().Informacoes());
    System.out.println("Saldo: "+conta.getSaldo());

    System.out.println("Deseja 1-depositar, 2-sacar?");
    int escolha = scan.nextInt();

    float valor;
    if(escolha == 1){
      System.out.println("Quanto de seja depositar?");
      valor = scan.nextFloat();
      conta.depositar(valor);
    }
    if(escolha == 2){
      System.out.println("Quanto de seja sacar?");
      valor = scan.nextFloat();
      conta.sacar(valor);
    }

    System.out.println(conta.getSaldo());
  }
}
