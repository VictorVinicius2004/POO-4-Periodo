abstract class Funcionario
{
  protected String nome;
  protected double salario;

  //construtor
  public Funcionario(String nome, double salario)
  {
    this.nome = nome;
    this.salario = salario;
  }

  //método concreto
  public double calcularSalarioFinal()
  {
    //retorna o salario do funcionario + o bonus daquele funcionario
    return salario + calcularBonus();
  }

  //metodo abstrato para calcular o bonus
  public abstract double calcularBonus();

  //gets e sets
  public String getNome()
  {
    return nome;
  }

  public void setNome(String nome)
  {
    this.nome = nome;
  }

  public double getSalario()
  {
    return salario;
  }

  public void setSalario(double salario)
  {
    this.salario = salario;
  }
}
