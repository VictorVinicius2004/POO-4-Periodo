import java.util.*;

public class MainQuadrado {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.print("Quadrado 1: ");
    double lado = scan.nextDouble();
    Quadrado q1 = new Quadrado(lado);
    System.out.print("Quadrado 2: ");
    lado = scan.nextDouble();
    Quadrado q2 = new Quadrado(lado);

    System.out.printf("Quadrado 1: \nPerímetro %.2f \nÁrea: %.2f\n",q1.calculoPerimetro(), q1.calculoArea());
    System.out.printf("Quadrado 2: \nPerímetro %.2f \nÁrea: %.2f\n",q2.calculoPerimetro(), q2.calculoArea());
  }
}
