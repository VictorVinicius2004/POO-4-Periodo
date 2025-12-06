import java.util.*;

public class Clinica {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    Paciente p1 = new Paciente();
    Paciente p2 = new Paciente();

    System.out.printf("Paciente 1 \nNome: ");
    p1.nome = scan.nextLine();
    System.out.printf("Peso: ");
    p1.peso = scan.nextDouble();
    System.out.printf("Altura: ");
    p1.altura = scan.nextDouble();
    scan.nextLine();

    System.out.printf("Paciente 2 \nNome: ");
    p2.nome = scan.nextLine();
    System.out.printf("Peso: ");
    p2.peso = scan.nextDouble();
    System.out.printf("Altura: ");
    p2.altura = scan.nextDouble();

    System.out.printf("\033[H\033[2J");

    System.out.printf("Paciente 1 \nNome: %s\n peso: %.2f \n altura: %.2f \n IMC: %.2f\n",p1.nome, p1.peso, p1.altura, p1.calcularIMC());
    System.out.printf("Paciente 2 \nNome: %s\n peso: %.2f \n altura: %.2f \n IMC: %.2f\n",p2.nome, p2.peso, p2.altura, p2.calcularIMC());
  }
}

