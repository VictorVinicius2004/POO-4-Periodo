import java.util.*;

public class desafioCalculadora {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Primeiro número: ");
        Calculadora x = new Calculadora();
        x.num = scan.nextDouble();

        while(true){
            System.out.println(x.num);
            System.out.print("Operador(+,-,*,/)(! para encerrar): ");
            char operador = scan.next().charAt(0);
            if(operador=='!') break;

            System.out.print("Outro número: ");
            double num2 = scan.nextDouble();

            boolean operadorInvalido = false;
            double result = 0;
            switch(operador){
                case '+':
                    result = x.sum(num2);
                    break;
                case '-':
                    result = x.sub(num2);
                    break;
                case '*':
                    result = x.mult(num2);
                    break;
                case '/':
                    result = x.div(num2);
                    break;
                default:
                    System.out.println("Operador inválido");
                    operadorInvalido = true;
            }

            if(!operadorInvalido){
                System.out.println(x.num + "" + operador + "" + num2 + "" + '=' + "" + result);
                x.num = result;
            }
        }
    }
}

