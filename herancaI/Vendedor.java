public class Vendedor extends Empregado{
  private Double totalDeVendas;
  private Double comissao;

  public Vendedor(String nome, String endereco, String telefone, int codigoSetor, Double salarioBase, Double imposto, Double totalDeVendas,Double comissao){
    super(nome, endereco, telefone, codigoSetor, salarioBase, imposto);
    this.totalDeVendas = totalDeVendas;
    this.comissao = comissao;
  }
}
