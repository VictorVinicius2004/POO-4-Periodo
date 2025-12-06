public class Pessoa {
  private String nome, cpf, endereco, telefone;
  private double renda;

  public Pessoa(String nome, String cpf, String endereco, String telefone, double renda){
    this.nome = nome;
    this.cpf = cpf;
    this.endereco = endereco;
    this.telefone = telefone;
    this.renda = renda;
  }

  public String Informacoes(){
      return "Nome: "+nome+" | CPF: "+cpf+" | endereço: "+endereco+" | telefone: "+telefone;
  }

  public String getNome(){
    return this.nome;
  }

  public String getCpf(){
    return this.cpf;
  }

  public String getEndereco(){
    return this.endereco;
  }

  public String getTelefone(){
    return this.telefone;
  }

  public double getRenda(){
    return this.renda;
  }

  public void setNome(String nome){
    this.nome = nome;
  }

  public void setCpf(String cpf){
    this.cpf = cpf;
  }

  public void setEndereco(String endereco){
    this.endereco = endereco;
  }

  public void setTelefone(String telefone){
    this.telefone = telefone;
  }

  public void setRenda(double renda){
    this.renda = renda;
  }
}

