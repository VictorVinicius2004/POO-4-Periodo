public class Carro extends Veiculo
{
  protected boolean cambioAutomatico;

  public Carro(int passageiros,int combustivel,Double rendimento,boolean cambioAutomatico)
  {
    super(passageiros,combustivel,rendimento);
    this.cambioAutomatico=cambioAutomatico;
  }

  @Override
  public Double autonomia()
  {
    Double multi = (cambioAutomatico)? 0.85 : 1.0;
    return super.autonomia() * multi;
  }

  public boolean getCambioAutomatico()
  {
    return cambioAutomatico;
  }

  public void setCambioAutomatico(boolean cambioAutomatico)
  {
    this.cambioAutomatico=cambioAutomatico;
  }
}
