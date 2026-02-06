public class EngenheiroCivil extends ProfissionalEngenharia
{
  private int projetosExecutados;

  public EngenheiroCivil(int projetosExecutados, String nome, int anosExperiencia, double valorHora)
  {
    super(nome,anosExperiencia,valorHora);
    super.tipo = 'C';
    this.projetosExecutados = projetosExecutados;
  }

  @Override
  public String exibirStatus()
  {
    return super.exibirStatus() + " / Projetos Executados: "+projetosExecutados;
  }

  public double calcularCustoConstrucao(double horasPrevistas)
  {
    double bonus = (projetosExecutados>30)? 20 : 0;
    return (valorHora * horasPrevistas) * ((100 + bonus) / 100); 
  }

  public int getProjetosExecutados()
  {
    return projetosExecutados;
  }

  public void setProjetosExecutados(int projetosExecutados)
  {
    this.projetosExecutados = projetosExecutados;
  }
}
