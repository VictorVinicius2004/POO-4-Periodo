import java.util.*;

public class Frota {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    Carro car = new Carro();
    car.abastecer(10);
    car.percorrerDistancia(12);

    System.out.printf("quilometragem: %.2f \ncombustível: %.2f\n",car.getQuilometragem(),car.getCombustivel());
  }
}
