import java.util.Scanner;

public class teste{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Nome: ");
        String nome = scan.nextLine();
        System.out.print("Nota 1: ");
        float nota1 = scan.nextFloat();
        System.out.print("Nota 2: ");
        float nota2 = scan.nextFloat();
        System.out.print("Nota 3: ");
        float nota3 = scan.nextFloat();
        float media = (nota1+nota2+nota3)/3;
        System.out.println("A média do aluno "+nome+" é " +media);
    }
}
