public class ContaBancaria {
  private Pessoa cliente;
  private int numeroDaConta;
  private double saldo;

  public ContaBancaria(Pessoa cliente, int numeroDaConta, double saldo){
    this.cliente = cliente;
    this.numeroDaConta = numeroDaConta;
    this.saldo = saldo;
  }

  public boolean sacar(float saque){
    if(saldo>=saque && saque>0){
      saldo -= saque;
      return true;
    }
    return false;
  }

  public boolean depositar(float deposito){
    if(deposito>0){
      saldo+=deposito;
      return true;
    }
    return false;
  }

  public Pessoa getCliente(){
    return cliente;
  }

  public int getNumeroDaConta(){
    return numeroDaConta;
  }

  public double getSaldo(){
    return saldo;
  }

  public void setCliente(Pessoa newCliente){
    cliente = newCliente;
  }

  public void setNumeroDaConta(int newNumero){
    numeroDaConta = newNumero;
  }
}
