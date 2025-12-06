public class Pessoa
{
  protected String nome;
  protected int cpf;
  protected String endereco;
  protected String rg;

  public Pessoa(String nome,int cpf,String endereco,String rg)
  {
    this.nome=nome;
    this.cpf=cpf;
    this.endereco=endereco;
    this.rg=rg;
  }

  public String getNome()
  {
    return nome;
  }

  public int getCpf()
  {
    return cpf;
  }

  public String getEndereco()
  {
    return endereco;
  }

  public String getRg()
  {
    return rg;
  }

  public void setNome(String nome)
  {
    this.nome = nome;
  }

  public void setCpf(int cpf)
  {
    this.cpf = cpf;
  }

  public void setEndereco(String endereco)
  {
    this.endereco = endereco;
  }

  public void setRg(String rg)
  {
    this.rg = rg;
  }
}
