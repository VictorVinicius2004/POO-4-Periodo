public class Setor
{
  private int codigoDoSetor;
  private String nome;

  public Setor(int codigo, String nome)
  {
    this.codigoDoSetor = codigo;
    this.nome = nome;
  }

  public Setor()
  {
    this.codigoDoSetor = 0;
    this.nome = "VAZIO";
  }

  public void printSetor()
  {
    System.out.println("Codigo do setor: "+codigoDoSetor+"\nNome: "+nome);
  }

  public int getCodigoDoSetor()
  {
    return codigoDoSetor;
  }

  public String getNome()
  {
    return nome;
  }

  public void setCodigoDoSetor(int novoCodigo)
  {
    this.codigoDoSetor = novoCodigo;
  }

  public void setNome(String nome)
  {
    this.nome = nome;
  }
}
