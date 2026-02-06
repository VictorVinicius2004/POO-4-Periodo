public class Vendedor extends Funcionario
{
  private int vendas;

  public Vendedor(int vendas, String nome, double salario)
  {
    super(nome,salario);
    this.vendas = vendas;
  }

  //implementação do método abstrato de Funcionario
  @Override
  public double calcularBonus()
  {
    //O vendedor receberá um bonus de 1% para cada venda acima da meta
    int meta = 30;
    if(vendas <= meta) return 0;
    else return ((vendas-meta) * 0.01) * super.getSalario();
  }

  //gets e sets
  public int GetVendas()
  {
    return vendas;
  }

  public void setVendas(int vendas)
  {
    this.vendas = vendas;
  }
}
