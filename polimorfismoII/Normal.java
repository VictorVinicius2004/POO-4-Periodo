public class Normal extends Ingresso
{
  private boolean pista;

  public Normal(boolean pista,Double valor)
  {
    super(valor);
    this.pista=pista;
  }

  @Override
  public String mostraValor()
  {
    if(!pista) return super.valor.toString();
    return String.valueOf(getValor()*1.1);
  }

  public boolean getPista()
  {
    return pista;
  }

  public void setPista(boolean pista)
  {
    this.pista=pista;
  }
}
