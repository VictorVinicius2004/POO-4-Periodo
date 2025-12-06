public class Fornecedor extends Pessoa{
  private Double credito;
  private Double divida;

  public Fornecedor(String nome, String endereco, String telefone, Double credito, Double divida){
    super(nome,endereco,telefone);
    this.credito = credito;
    this.divida = divida;
  }

  public Double obterSaldo(){
    return credito-divida;
  }

  public Double getDivida(){
    return divida;
  }

  public Double getCredito(){
    return credito;
  }

  public void setDivida(Double divida){
    this.divida = divida;
  }

  public void setCredito(Double credito){
    this.credito = credito;
  }
}
