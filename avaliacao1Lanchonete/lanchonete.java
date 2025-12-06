import java.util.*;

public class lanchonete {
  public static final int BIGMAC = 1;
  public static final int HAMBURGER = 2;
  public static final int CHEESEBURGER = 3;
  public static final int BATATA = 4;
  public static final int REFRIGERANTE = 5;
  public static final int COOKIE = 6;

  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    do{
      System.out.println("1 - BigMac");
      System.out.println("2 - Hamburger");
      System.out.println("3 - CheesseBurguer");
      System.out.println("4 - sair");

      int produto;
      boolean sair = false;
      switch(scan.nextInt()){
        case BIGMAC: produto = BIGMAC; break;
        case HAMBURGER: produto = HAMBURGER; break;
        case CHEESEBURGER: produto = CHEESEBURGER; break;
        case 4: sair = true;
      }


    }while(true);
  }
}
