public class Veiculo
{
  protected int passageiros;
  protected int combustivel;
  protected Double rendimento;

  public Veiculo(int passageiros,int combustivel,Double rendimento)
  {
    this.passageiros=passageiros;
    this.combustivel=combustivel;
    this.rendimento=rendimento;
  }

  public Double autonomia()
  {
    return combustivel*rendimento;
  }

  public int getPassageiros()
  {
    return passageiros;
  }

  public int getCombustivel()
  {
    return combustivel;
  }

  public Double getRendimento()
  {
    return rendimento;
  }

  public void setPassageiros(int p)
  {
    passageiros=p;
  }

  public void setCombustivel(int c)
  {
    combustivel=c;
  }

  public void setRendimento(Double r)
  {
    rendimento=r;
  }
}
