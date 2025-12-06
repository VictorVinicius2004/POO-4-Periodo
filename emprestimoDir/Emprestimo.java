public class Emprestimo {
  private String nomeCliente;
  private double renda;

  public Emprestimo(){
    nomeCliente=null;
    renda=0.0;
  }

  public Emprestimo(String nomeCliente, double renda){
    this.nomeCliente=nomeCliente;
    this.renda=renda;
  }

  public double calculaEmprestimo(){
    return renda*4;
  }

  public double calculaEmprestimo(int multi){
    if(multi>=2 && multi<=10)
      return renda*multi;
    return 0.0;
  }

  public double calculaEmprestimo(double taxa){
    if(taxa>=1 && taxa<=15)
      return renda*5-(renda*(taxa/100));
    return 0.0;
  }

  public String getCliente(){
    return nomeCliente;
  }

  public void setCliente(String nomeCliente){
    this.nomeCliente=nomeCliente;
  }

  public double getRenda(){
    return renda;
  }

  public void setRenda(double renda){
    this.renda=renda;
  }
}
