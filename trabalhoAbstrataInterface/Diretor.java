class Diretor extends Funcionario implements Autenticavel
{
  private String senha;

  public Diretor(String senha, String nome, double salario)
  {
      super(nome, salario);
      this.senha = senha;
  }

  @Override
  public double calcularBonus()
  {
      return salario * 0.30;
  }

  @Override
  public boolean autenticar(String senha)
  {
      return this.senha.equals(senha);
  }
}

