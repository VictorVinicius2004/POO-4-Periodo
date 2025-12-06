public class Quadrado {
  double lado;

  public Quadrado(double lado){
    this.lado = lado;
  }

  public double calculoArea(){
    return lado*lado;
  }

  public double calculoPerimetro(){
    return 4*lado;
  }
}
