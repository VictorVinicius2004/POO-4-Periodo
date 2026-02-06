public class TesteLogin
{
  public static void main(String[] args)
  {
    // Vetor do tipo da interface
    Autenticavel[] usuarios = new Autenticavel[2];

    //Instanciação de um Gerente e um Diretor
    usuarios[0] = new Gerente("1234", "Carlos", 8000);
    usuarios[1] = new Diretor("abcd", "Marcos", 12000);

    //tratando todos como Autenticavel
    for (int i = 0; i<usuarios.length; i++)
    {
      if (usuarios[i].autenticar("1234"))
        System.out.println("Login realizado com sucesso!");
      else
        System.out.println("Senha incorreta.");
    }
  }
}

