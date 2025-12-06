public class Pessoa
{
  protected String nome;
  protected String endereco;
  protected String telefone;

  public Pessoa(String nome, String endereco, String telefone)
  {
    this.nome = nome;
    this.endereco = endereco;
    this.telefone = telefone;
  }

  public Pessoa()
  {
    this.nome = "VAZIO";
    this.endereco = "VAZIO";
    this.telefone = "VAZIO";
  }

  public void printPessoa()
  {
    System.out.println("Nome: "+nome+"\nEndereço: "+endereco+"\nTelefone: "+telefone);
  }

  public String getNome()
  {
    return nome;
  }

  public String getEndereco()
  {
    return endereco;
  }

  public String getTelefone()
  {
    return telefone;
  }

  public void setNome(String nome)
  {
    this.nome = nome;
  }

  public void setEndereco(String endereco)
  {
    this.endereco = endereco;
  }

  public void setTelefone(String telefone)
  {
    this.telefone = telefone;
  }
}
