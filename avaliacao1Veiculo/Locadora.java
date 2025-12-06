import java.util.*;

//public Veiculo(String placa, String modelo, String tipo)
//public Veiculo(String placa, String modelo, String tipo, int quilometragem)
//public double calcularLocacao(int dias)
//public double calcularLocacao(int dias, int kmRodados)
//public double calcularLocacao(int dias, int kmRodados, boolean seguro)
//public String exibirDetalhes()

public class Locadora {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    Veiculo v0 = new Veiculo("abc123","fusca","ECONOMICO");
    Veiculo v1 = new Veiculo("def456","hilux","SUV",50);
    Veiculo v2 = new Veiculo("ghi789","ferrari","LUXO",100);

    do{
      System.out.println("0 - veiculo 0");
      System.out.println("1 - veiculo 1");
      System.out.println("2 - veiculo 2");
      System.out.println("3 - Sair");
      int escolha = scan.nextInt();

      boolean sair = false;
      switch(escolha){
        case 0:
          do{
            int dias, kmRodados;
            boolean seguro;
            System.out.println("1 - calcularLocacao(dias)");
            System.out.println("2 - calcularLocacao(dias,kmRodados)");
            System.out.println("3 - calcularLocacao(dias,kmRodados,seguro)");
            System.out.println("4 - exibir detalhes");
            System.out.println("5 - voltar");
            int opcao = scan.nextInt();

            boolean voltar = false;
            switch(opcao){
              case 1:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.println(v0.calcularLocacao(dias));
                break;
              case 2:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.print("KM: ");
                kmRodados = scan.nextInt();
                System.out.println(v0.calcularLocacao(dias,kmRodados));
                break;
              case 3:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.print("KM: ");
                kmRodados = scan.nextInt();
                System.out.print("Seguro(0 - nao,qualquer outro número - sim): ");
                int temp = scan.nextInt();
                seguro = (temp==0)? false : true;
                System.out.println(v0.calcularLocacao(dias,kmRodados,seguro));
                break;
              case 4:
                System.out.println(v0.exibirDetalhes());
                break;
              case 5:
                voltar = true;
            }

            if(voltar) break;
          }while(true);
          break;
        case 1:
          do{
            int dias, kmRodados;
            boolean seguro;
            System.out.println("1 - calcularLocacao(dias)");
            System.out.println("2 - calcularLocacao(dias,kmRodados)");
            System.out.println("3 - calcularLocacao(dias,kmRodados,seguro)");
            System.out.println("4 - exibir detalhes");
            System.out.println("5 - voltar");
            int opcao = scan.nextInt();

            boolean voltar = false;
            switch(opcao){
              case 1:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.println(v1.calcularLocacao(dias));
                break;
              case 2:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.print("KM: ");
                kmRodados = scan.nextInt();
                System.out.println(v1.calcularLocacao(dias,kmRodados));
                break;
              case 3:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.print("KM: ");
                kmRodados = scan.nextInt();
                System.out.print("Seguro(0 - nao,qualquer outro número - sim): ");
                int temp = scan.nextInt();
                seguro = (temp==0)? false : true;
                System.out.println(v1.calcularLocacao(dias,kmRodados,seguro));
                break;
              case 4:
                System.out.println(v1.exibirDetalhes());
                break;
              case 5:
                voltar = true;
            }
            if(voltar) break;
          }while(true);
          break;
        case 2:
          do{
            int dias, kmRodados;
            boolean seguro;
            System.out.println("1 - calcularLocacao(dias)");
            System.out.println("2 - calcularLocacao(dias,kmRodados)");
            System.out.println("3 - calcularLocacao(dias,kmRodados,seguro)");
            System.out.println("4 - exibir detalhes");
            System.out.println("5 - voltar");
            int opcao = scan.nextInt();

            boolean voltar = false;
            switch(opcao){
              case 1:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.println(v2.calcularLocacao(dias));
                break;
              case 2:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.print("KM: ");
                kmRodados = scan.nextInt();
                System.out.println(v2.calcularLocacao(dias,kmRodados));
                break;
              case 3:
                System.out.print("Dias: ");
                dias = scan.nextInt();
                System.out.print("KM: ");
                kmRodados = scan.nextInt();
                System.out.print("Seguro(0 - nao,qualquer outro número - sim): ");
                int temp = scan.nextInt();
                seguro = (temp==0)? false : true;
                System.out.println(v2.calcularLocacao(dias,kmRodados,seguro));
                break;
              case 4:
                System.out.println(v2.exibirDetalhes());
                break;
              case 5:
                voltar = true;
            }

            if(voltar) break;
          }while(true);
          break;
        case 3:
          sair = true;
      }
      if(sair) break;
    }while(true);
  }
}
