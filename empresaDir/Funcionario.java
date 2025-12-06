public class Funcionario {
  String nome;
  double horasTrabalhadas, valorHora;

  public double salarioFinal(){
    return (horasTrabalhadas*valorHora)*0.89;
  }
}

