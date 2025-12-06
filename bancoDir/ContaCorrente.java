public class ContaCorrente {
  private String nome;
  private int senha, numero;
  private double saldo;

  public ContaCorrente(String cliente, int numero){
    this.senha = 0;
    this.saldo = 0.0;
    this.nome = cliente;
    this.numero = numero;
  }

  public boolean cadastrarSenha(int senha){
    if(this.senha!=0)
      return false;
    this.senha = senha;
    return true;
  }

  public boolean alterarSenha(int senha, int novaSenha){
    if(senha!=this.senha)
      return false;
    this.senha=senha;
    return true;
  }

  public boolean debitar(int senha, int valor){
    if(this.senha!=senha)
      return false;
    this.saldo-=valor;
    return true;
  }

  public boolean creditar(int senha, int valor){
    if(this.senha!=senha)
      return false;
    this.saldo+=valor;
    return true;
  }

  public String consultaSaldo(int senha){
    if(senha!=this.senha)
      return "SENHA INVÁLIDA";

    return this.nome + ": " + saldo;
  }
}
