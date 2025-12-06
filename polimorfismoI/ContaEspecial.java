public class ContaEspecial extends ContaBancaria
{
  private Double limite;

  public ContaEspecial(Double limite,Pessoa cliente,int numeroDaConta,Double saldo)
  {
    super(cliente,numeroDaConta,saldo);
    this.limite=limite;
  }

  @Override
  public boolean sacar(Double valor)
  {
    if(limite*-1<=super.saldo-valor)
    {
      super.saldo-=valor;
      return true;
    }
    return false;
  }

  public Double getLimite()
  {
    return limite;
  }

  public void setLimite(Double limite)
  {
    this.limite=limite;
  }
}
