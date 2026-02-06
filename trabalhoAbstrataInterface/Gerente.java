public class Gerente extends Funcionario implements Autenticavel
{
  private String senha;

  public Gerente(String senha, String nome, double salario)
  {
    super(nome,salario);
    this.senha = senha;
  }

  //implementação da classe abstrata
  @Override
  public double calcularBonus()
  {
    //o gerente tem um bonus fixo de 20%
    return salario * 0.2;
  }

  //implementação do método da interface
  @Override
  public boolean autenticar(String senha)
  {
    return (this.senha.equals(senha))? true : false;
  }
}
