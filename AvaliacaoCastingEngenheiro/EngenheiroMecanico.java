public class EngenheiroMecanico extends ProfissionalEngenharia
{
  private int maquinasDesenvolvidas;

  public EngenheiroMecanico(int maquinasDesenvolvidas, String nome, int anosExperiencia,double valorHora)
  {
    super(nome,anosExperiencia,valorHora);
    super.tipo = 'M';
    this.maquinasDesenvolvidas = maquinasDesenvolvidas;
  }

  @Override
  public String exibirStatus()
  {
    return super.exibirStatus() + " / Máquinas Desenvolvidas: "+maquinasDesenvolvidas;
  }

  public double calcularCustoProjetoMecanico(double horasPrevistas)
  {
    double bonus = (maquinasDesenvolvidas>20)? 10 : 0;
    return (valorHora * horasPrevistas) * ((100 + bonus) / 100); 
  }

  public int getMaquinasDesenvolvidas()
  {
    return maquinasDesenvolvidas;
  }

  public void setMaquinasDesenvolvidas(int maquinasDesenvolvidas)
  {
    this.maquinasDesenvolvidas = maquinasDesenvolvidas;
  }
}
