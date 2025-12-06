public class Empregado extends Pessoa{
  protected int codigoSetor;
  protected Double salarioBase;
  protected Double imposto;

  public Empregado(String nome, String endereco, String telefone, int codigoSetor, Double salarioBase, Double imposto){
    super(nome,endereco,telefone);
    this.codigoSetor = codigoSetor;
    this.salarioBase = salarioBase;
    this.imposto = imposto;
  }

  public int getCodigoSetor(){
    return codigoSetor;
  }

  public Double getSalarioBase(){
    return salarioBase;
  }

  public Double getImposto(){
    return imposto;
  }

  public void setCodigoSetor(int codigo){
    this.codigoSetor = codigo;
  }

  public void setSalarioBase(Double salarioBase){
    this.salarioBase = salarioBase;
  }

  public void setImposto(Double imposto){
    this.imposto = imposto;
  }
}
