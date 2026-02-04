import java.util.*;

public class Frota
{
  private static void cadastrarPickup(Carro[] carros)
  {    
    Scanner scan = new Scanner(System.in);
    System.out.println("Digite a quantidade de passageiros");
    int passageiros = scan.nextInt();
    System.out.println("Digite a quantidade de combustível");
    int combustivel = scan.nextInt();
    System.out.println("Digite o rendimento");
    Double rendimento = scan.nextDouble();
    System.out.println("Cambio automático?(1 - sim,outra coisa - não)");
    boolean cambioAutomatico = ((scan.nextInt()==1)? true : false);
    System.out.println("Digite a capacidade de carga");
    int capacidadeCarga = scan.nextInt();
    System.out.println("Digite o peso de carga");
    int pesoCarga = scan.nextInt();

    for(int i=0; i<carros.length; i++)
    {
      if(carros[i]==null)
        carros[i] = new Pickup(passageiros,combustivel,rendimento,cambioAutomatico,capacidadeCarga,pesoCarga);
        System.out.println("Carro cadastrado com sucesso");
        return;
    }
    System.out.println("Não há mais espaço para cadastrar outro carro");
  }

  private static void cadastrarHatch(Carro[] carros)
  {
    Scanner scan = new Scanner(System.in);
    System.out.println("Digite a quantidade de passageiros");
    int passageiros = scan.nextInt();
    System.out.println("Digite a quantidade de combustível");
    int combustivel = scan.nextInt();
    System.out.println("Digite o rendimento");
    Double rendimento = scan.nextDouble();
    System.out.println("Cambio automático?(1 - sim,outra coisa - não)");
    boolean cambioAutomatico = ((scan.nextInt()==1)? true : false);
    System.out.println("Digite o bagageiro");
    int bagageiro = scan.nextInt();

    for(int i=0; i<carros.length; i++)
    {
      if(carros[i]==null)
        carros[i] = new Hatch(passageiros,combustivel,rendimento,cambioAutomatico,bagageiro);
        System.out.println("Carro cadastrado com sucesso");
        return;
    }
    System.out.println("Não há mais espaço para cadastrar outro carro");
  }

  public static void mostrarCarros()
  {
    
  }

  public void excluirCarro(Carro[] carros)
  {
    System.out.println("Não fazido\n");
  }

  private static int menu()
  {
    System.out.println("[1] - cadastrar Pickup");
    System.out.println("[2] - cadastrar Hatch");
    System.out.println("[3] - mostrar carros cadastrados");
    System.out.println("[4] - excluir carro");
    System.out.println("[5] - edit carro");
    System.out.println("[6] - calcular autonomia");
    System.out.println("[7] - calcular volume de Hatch");
    System.out.println("[0] - sair");
    Scanner scan = new Scanner(System.in);
    int escolha = scan.nextInt();
    return escolha;
  }

  public static void main(String[] args)
  {

    Carro[] carros = new Carro[10];
    do
    {
      switch(menu())
      {
        case 1:
          cadastrarPickup(carros);
          break;
        case 2:
          cadastrarHatch(carros);
          break;
        case 3:

      }
    }while(true);
  }
}
