public class Pedidos {
  private final int BIGMAC = 1;
  private final int HAMBURGER = 2;
  private final int CHEESEBURGER = 3;
  private final double VALOR_BIGMAC = 20.0;
  private final double VALOR_HAMBURGER = 12.0;
  private final double VALOR_CHEESEBURGER = 15.0;
  private final double BATATA = 0.05;
  private final double REFRIGERANTE = 0.02;
  private final double COOKIE = 2.00;

  private int codigo;
  private String cliente;
  private double valor;

  public Pedidos(int codigo){
    this.codigo = codigo;
    this.valor = 0.0;
    this.cliente = "Não informado";
  }

  public Pedidos(int codigo, String cliente){
    this.codigo = codigo;
    this.valor = 0.0;
    this.cliente = cliente;
  }

  private double valorProduto(int produto){
    switch(produto){
      case BIGMAC:
        return VALOR_BIGMAC;
      case HAMBURGER:
        return VALOR_HAMBURGER;
      case CHEESEBURGER:
        return VALOR_CHEESEBURGER;
    }
    return 0.0;
  }

  public String adiciona(int produto){
    return "Pedido "+ this.codigo +"-Cliente: "+ this.cliente +"-Total R$ "+ valorProduto(produto);
  }

  public String adiciona(int produto, double batata){
    double valor = valorProduto(produto)+(BATATA*batata);
    return "Pedido "+ this.codigo +"-Cliente: "+ this.cliente +"-Total R$ "+ valor;
  }

  public String adiciona(int produto, double batata, double refrigerante){
    double valor = valorProduto(produto)+(BATATA*batata)+(REFRIGERANTE*refrigerante);
    return "Pedido "+ this.codigo +"-Cliente: "+ this.cliente +"-Total R$ "+ valor;
  }

  public String adiciona(int produto, double batata, int cookie){
    double valor = valorProduto(produto)+(BATATA*batata)+(COOKIE*cookie);
    return "Pedido "+ this.codigo +"-Cliente: "+ this.cliente +"-Total R$ "+ valor;
  }
}
