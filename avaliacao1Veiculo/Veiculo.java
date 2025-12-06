public class Veiculo {
  private String placa, modelo, tipo;
  private int quilometragem;

  public Veiculo(String placa, String modelo, String tipo){
    this.placa=placa;
    this.modelo=modelo;
    this.tipo=tipo;
    this.quilometragem=0;
  }

  public Veiculo(String placa, String modelo, String tipo,int quilometragem){
    this.placa=placa;
    this.modelo=modelo;
    this.tipo=tipo;
    this.quilometragem=quilometragem;
  }

  private double valorDiaria(){
    return (tipo=="ECONOMICO")? 100.0 :
      (tipo=="SUV")? 150.0 : 250.0;
  }

  public double calcularLocacao(int dias){
    return dias * valorDiaria();
  }

  public double calcularLocacao(int dias, int kmRodados){
    return dias * valorDiaria() + kmRodados*0.1;
  }

  public double calcularLocacao(int dias, int kmRodados, boolean seguro){
    double adicionalSeguro = (seguro)? 50.0 : 0.0;
    return dias * (valorDiaria()+adicionalSeguro) + kmRodados*0.1;
  }

  public String exibirDetalhes(){
    return "Placa: " +placa+ " | Modelo: " +modelo+ " | Tipo: " +tipo+ " | Quilometragem: " +quilometragem+ " | Diária: " + valorDiaria();
  }
}
