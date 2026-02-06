public class EngenheiroEletrico extends ProfissionalEngenharia
{
  private int circuitosProjetados;

  public EngenheiroEletrico(int circuitosProjetados, String nome, int anosExperiencia, double valorHora)
  {
    super(nome,anosExperiencia,valorHora);
    super.tipo = 'E';
    this.circuitosProjetados=circuitosProjetados;
  }

  @Override
  public String exibirStatus()
  {
    return super.exibirStatus() + " / Circuitos Projetados: "+circuitosProjetados;
  }

  public double calcularCustoInstalacao(double horasPrevistas)
  {
    double bonus = (circuitosProjetados>60)? 15 : 0;
    return (valorHora * horasPrevistas) * ((100 + bonus) / 100); 
  }
  
  public int getCircuitosProjetados()
  {
    return circuitosProjetados;
  }

  public void setCircuitosProjetados(int circuitosProjetados)
  {
    this.circuitosProjetados = circuitosProjetados;
  }
}
