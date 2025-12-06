public class CamaroteSuperior extends Vip
{
  private char classe;

  public CamaroteSuperior(char classe,Double adicional,Double valor)
  {
    super(adicional,valor);
    this.classe=classe;
  }

  @Override
  public String mostraValor()
  {
    if(classe=='A')
    {
      return String.valueOf(super.valorMaisAdicional()*1.75);
    } else if(classe=='B')
    {
      return String.valueOf(super.valorMaisAdicional()*1.5);
    } else
    {
      return super.mostraValor();
    }
  }
}
