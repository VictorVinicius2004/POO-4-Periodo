public class Pessoa {
  private String nome,sexo;
  private int mesNascimento, anoNascimento;


  public Pessoa(String nome){
    this.nome=nome;
    this.sexo="masculino";
    this.mesNascimento=1;
    this.anoNascimento=2000;
  }

  public Pessoa(String nome, String sexo, int mesNascimento, int anoNascimento){
    this.nome=nome;
    this.sexo=sexo;
    this.mesNascimento=mesNascimento;
    this.anoNascimento=anoNascimento;
  }

  public int mostraIdade(){
    return (mesNascimento>=10)? 2018-anoNascimento : 2018-anoNascimento-1;
  }

  public int mostraIdade(int mes, int ano){
    return (mesNascimento>=mes)? ano-anoNascimento : ano-anoNascimento-1;
  }
}
