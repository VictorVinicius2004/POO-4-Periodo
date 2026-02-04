public class Pickup extends Carro
{
  private int capacidadeCarga;
  private int pesoCarga;

  public Pickup(int passageiros,int combustivel,double rendimento,boolean cambioautomatico,int capacidadeCarga,int pesoCarga)
  {
    super(passageiros,combustivel,rendimento,cambioautomatico);
    this.capacidadeCarga=capacidadeCarga;
    this.pesoCarga=pesoCarga;
  }

  @Override
  public Double autonomia()
  {
    return super.autonomia() * ((pesoCarga==0)? 1.0 : (pesoCarga<capacidadeCarga)? 0.75 : 0.50);
  }
}
