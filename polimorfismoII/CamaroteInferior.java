public class CamaroteInferior extends Vip
{
  private String localizacao;

  public CamaroteInferior(String localizacao,Double adicional,Double valor)
  {
    super(adicional,valor);
    this.localizacao=localizacao;
  }

  @Override
  public String mostraValor()
  {
    if(localizacao.equalsIgnoreCase("frontal"))
    {
      return String.valueOf(super.valorMaisAdicional()*1.35);
    } else if(localizacao.equalsIgnoreCase("lateral"))
    {
      return String.valueOf(super.valorMaisAdicional()*1.2);
    } else
    {
      return super.mostraValor();
    }
  }

  public String getLocalizacao()
  {
    return localizacao;
  }

  public void setLocalizacao(String localizacao)
  {
    this.localizacao=localizacao;
  }
}
