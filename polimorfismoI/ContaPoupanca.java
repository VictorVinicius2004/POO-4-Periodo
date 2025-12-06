public class ContaPoupanca extends ContaBancaria
{
  private int diaDeRendimento;

  public ContaPoupanca(int diaDeRendimento,Pessoa cliente,int numeroDaconta,Double saldo)
  {
    super(cliente,numeroDaconta,saldo);
    this.diaDeRendimento=diaDeRendimento;
  }

  public Double calcularNovoSaldo(Double taxa)
  {
    return super.saldo*(1+(taxa/100));
  }

  public int getDiaDeRendimento()
  {
    return diaDeRendimento;
  }

  public void setDiaDeRendimento(int dia)
  {
    this.diaDeRendimento=dia;
  }
}
