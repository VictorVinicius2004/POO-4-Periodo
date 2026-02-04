public class Pessoa
{
  private String nome;
  private String endereco;
  private String telefone;

  public Pessoa(String nome, String endereco, String telefone)
  {
    this.nome = nome;
    this.endereco = endereco;
    this.telefone = telefone;
  }

  public Pessoa(String nome)
  {
    this.nome = nome;
    endereco = null;
    telefone = null;
  }

  public String toString()
  {
    return "Nome: "+nome+", Endereco: "+endereco+", Telefone: "+telefone;
  }
}
