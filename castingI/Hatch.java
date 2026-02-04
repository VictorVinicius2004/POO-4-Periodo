public class Hatch extends Carro
{
  private int bagageiro;

  public Hatch(int passageiros,int combustivel,double rendimento,boolean cambioautomatico,int bagageiro)
  {
    super(passageiros,combustivel,rendimento,cambioautomatico);
    this.bagageiro=bagageiro;
  }

  public Double calculaVolume(int passageiros)
  {
    return bagageiro * ((passageiros>3)? 1.0 : (passageiros==3)? 1.5 : 2.0);
  }

  public int getBagageiro()
  {
    return bagageiro;
  }

  public void setBagageiro(int bagageiro)
  {
    this.bagageiro=bagageiro;
  }
}
