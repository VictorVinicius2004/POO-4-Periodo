public class ContaBancaria
{
  protected Pessoa cliente;
  protected int numeroDaConta;
  protected Double saldo;

  public ContaBancaria(Pessoa cliente,int numeroDaConta,Double saldo)
  {
    this.cliente=cliente;
    this.numeroDaConta=numeroDaConta;
    this.saldo=saldo;
  }

  public boolean sacar(Double valor)
  {
    if(valor<=saldo)
    {
      saldo-=valor;
      return true;
    }
    return false;
  }

  public boolean depositar(Double valor)
  {
    saldo+=valor;
    return true;
  }

  public Pessoa getCliente()
  {
    return cliente;
  }

  public int getNumeroDaConta()
  {
    return numeroDaConta;
  }

  public Double getSaldo()
  {
    return saldo;
  }

  public void setCliente(Pessoa cliente)
  {
    this.cliente = cliente;
  }

  public void setNumeroDaConta(int numero)
  {
    this.numeroDaConta=numero;
  }

  public void setSaldo(Double saldo)
  {
    this.saldo=saldo;
  }
}
