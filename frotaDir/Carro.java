public class Carro {
  private double combustivel, quilometragem;

  public Carro(){
    this.combustivel = 0;
    this.quilometragem = 0;
  }

  public double autonomia(){
    return combustivel*12;
  }

  public void percorrerDistancia(double distancia){
    if(distancia<=autonomia()){
      quilometragem+=distancia;
      combustivel-=distancia/12;
    }
  }

  public void abastecer(double litros){
    combustivel+=litros;
  }

  public double getCombustivel(){
    return combustivel;
  }

  public void setCombustivel(double combustivel){
    this.combustivel = combustivel;
  }

  public double getQuilometragem(){
    return quilometragem;
  }

  public void setQuilometragem(double quilometragem){
    this.quilometragem = quilometragem;
  }
}
