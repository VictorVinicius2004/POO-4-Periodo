public class Fornecedor extends Pessoa
{
  private float credito;
  private float divida;

  public Fornecedor(float credito, float divida, String nome, String endereco, String telefone)
  {
    super(nome,endereco,telefone);
    this.credito = credito;
    this.divida = divida;
  }

  public Fornecedor(float credito, float divida)
  {
    super();
    this.credito = credito;
    this.divida = divida;
  }

  public Fornecedor(String nome, String endereco, String telefone)
  {
    super(nome,endereco,telefone);
    this.credito = 0.0f;
    this.divida = 0.0f;
  }

  public float obterSaldo()
  {
    return credito-divida;
  }

  public void printFornecedor()
  {
    super.printPessoa();
    System.out.println("Saldo: "+obterSaldo());
  }

  public float getCredito()
  {
    return credito;
  }

  public float getDivida()
  {
    return divida;
  }

  public void setCredito(float credito)
  {
    this.credito = credito;
  }

  public void setDivida(float divida)
  {
    this.divida = divida;
  }
}
