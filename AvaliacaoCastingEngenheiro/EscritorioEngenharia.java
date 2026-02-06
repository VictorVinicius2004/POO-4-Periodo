public class EscritorioEngenharia
{
  private ProfissionalEngenharia[] profissionais = new ProfissionalEngenharia[10];

  public boolean adicionarProfissional(EngenheiroCivil e)
  {
    for(int i=0; i<profissionais.length; i++)
      if(profissionais[i] == null)
      {
        profissionais[i] = new EngenheiroCivil(e.getProjetosExecutados(),e.getNome(),e.getAnosExperiencia(),e.getValorHora());
        return true;
      }
    return false;
  }

  public boolean adicionarProfissional(EngenheiroEletrico e)
  {
    for(int i=0; i<profissionais.length; i++)
      if(profissionais[i] == null)
      {
        profissionais[i] = new EngenheiroEletrico(e.getCircuitosProjetados(),e.getNome(),e.getAnosExperiencia(),e.getValorHora());
        return true;
      }
    return false;
  }

  public boolean adicionarProfissional(EngenheiroMecanico e)
  {
    for(int i=0; i<profissionais.length; i++)
      if(profissionais[i] == null)
      {
        profissionais[i] = new EngenheiroMecanico(e.getMaquinasDesenvolvidas(),e.getNome(),e.getAnosExperiencia(),e.getValorHora());
        return true;
      }
    return false;
  }

  public ProfissionalEngenharia buscarProfissional(String nome)
  {
    for(int i=0; i<profissionais.length; i++)
      if(profissionais[i].nome.equalsIgnoreCase(nome))
        return profissionais[i];
    return null;
  }

  public double calcularCustoProjeto(ProfissionalEngenharia p, double horas)
  {
    switch(p.tipo)
    {
      case 'C':
        EngenheiroCivil ec = (EngenheiroCivil) p;
        return ec.calcularCustoConstrucao(horas);
      case 'E':
        EngenheiroEletrico ee = (EngenheiroEletrico) p;
        return ee.calcularCustoInstalacao(horas);
      case 'M':
        EngenheiroMecanico em = (EngenheiroMecanico) p;
        return em.calcularCustoProjetoMecanico(horas);
    }
    return 0;
  }
}
