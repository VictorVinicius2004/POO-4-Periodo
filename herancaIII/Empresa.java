public class Empresa
{
  private Setor[] setores;
  private Empregado[] empregados;
  private Fornecedor[] fornecedores;

  public Empresa(int numSetores, int numEmpregados, int numFornecedores)
  {
    this.setores = new Setor[numSetores];
    this.empregados = new Empregado[numEmpregados];
    this.fornecedores = new Fornecedor[numFornecedores];
  }

  public void listaSetores()
  {
    System.out.println("Setores:");
    for(int i=0; i<setores.length; i++)
    {
      if(setores[i]==null) break;
      setores[i].printSetor();
      System.out.printf("\n");
    }
  }

  public void listaEmpregados()
  {
    System.out.println("Empregados:");
    for(int i=0; i<empregados.length; i++)
    {
      if(empregados[i]==null) break;
      empregados[i].printEmpregado();
      System.out.printf("\n");
    }
  }

  public void listaFornecedores()
  {
    System.out.println("Fornecedores:");
    for(int i=0; i<fornecedores.length; i++)
    {
      if(fornecedores[i]==null) break;
      fornecedores[i].printFornecedor();
      System.out.printf("\n");
    }
  }

  public boolean addEmpregado(Setor setor,
                           float salarioBase,
                           float imposto,
                           String nome,
                           String endereco,
                           String telefone)
  {
    for(int i=0; i<empregados.length; i++)
    {
      if(empregados[i]==null)
      {
        empregados[i] = new Empregado(setor,salarioBase,imposto,nome,endereco,telefone);
        return true;
      }
    }
    return false;
  }

  public boolean addFornecedor(float credito,float divida,String nome,String endereco,String telefone)
  {
    for(int i=0; i<fornecedores.length; i++)
    {
      if(fornecedores[i]==null)
      {
        fornecedores[i] = new Fornecedor(credito,divida,nome,endereco,telefone);
        return true;
      }
    }
    return false;
  }

  public boolean addSetor(int codigo,String nome)
  {
    for(int i=0; i<setores.length; i++)
    {
      if(setores[i]==null)
      {
        setores[i] = new Setor(codigo,nome);
        return true;
      }
    }
    return false;
  }
}
