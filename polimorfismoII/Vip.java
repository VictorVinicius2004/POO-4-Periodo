public class Vip extends Ingresso
{
  protected Double adicional;

  public Vip(Double adicional,Double valor)
  {
    super(valor);
    this.adicional=adicional;
  }

  @Override
  public String mostraValor()
  {
    return String.valueOf(getValor()+adicional);
  }

  public Double valorMaisAdicional()
  {
    return getValor()+adicional;
  }

  public Double getAdicional()
  {
    return adicional;
  }

  public void setAdicional(Double adicional)
  {
    this.adicional=adicional;
  }
}
