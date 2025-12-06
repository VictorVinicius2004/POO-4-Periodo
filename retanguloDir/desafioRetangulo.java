import java.util.*;

public class desafioRetangulo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Retangulo retangulo = new Retangulo();

        System.out.println("Digite a largura: ");
        retangulo.largura = scan.nextInt();
        System.out.println("Digite o comprimento: ");
        retangulo.comprimento = scan.nextInt();


        System.out.println("Perímetro: " + retangulo.perimetro());
        System.out.println("Área: " + retangulo.area());
        retangulo.printVertical();
    }
}

