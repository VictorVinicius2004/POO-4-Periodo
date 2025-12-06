public class Empregado extends Pessoa
{
  protected Setor setor;
  protected float salarioBase;
  protected float imposto;

  public Empregado(Setor setor, float salarioBase, float imposto, String nome, String endereco, String telefone)
  {
    super(nome,endereco,telefone);
    this.setor = setor;
    this.salarioBase = salarioBase;
    this.imposto = imposto;
  }

  public Empregado(Setor setor, float salarioBase, float imposto)
  {
    super();
    this.setor = setor;
    this.salarioBase = salarioBase;
    this.imposto = imposto;
  }

  public Empregado(String nome, String endereco, String telefone)
  {
    super(nome,endereco,telefone);
    this.setor = null;
    this.salarioBase = 0.0f;
    this.imposto = 0.0f;
  }

  public Empregado()
  {
    super();
    this.setor = null;
    this.salarioBase = 0.0f;
    this.imposto = 0.0f;
  }

  public float calculaSalario()
  {
    return salarioBase-imposto;
  }

  public void printEmpregado()
  {
    super.printPessoa();
    if(setor!=null) setor.printSetor();
    System.out.println("Salário: "+calculaSalario());
  }

  public Setor getSetor()
  {
    return setor;
  }

  public float getSalarioBase()
  {
    return salarioBase;
  }

  public float getImposto()
  {
    return imposto;
  }

  public void setSetor(Setor setor)
  {
    this.setor = setor;
  }

  public void setSalarioBase(float salarioBase)
  {
    this.salarioBase = salarioBase;
  }

  public void setImposto(float imposto)
  {
    this.imposto = imposto;
  }
}
