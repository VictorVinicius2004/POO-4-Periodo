public class Calculadora {
  double num;

  public double sum(double numExterno){
    return num + numExterno;
  }

  public double sub(double numExterno){
    return num - numExterno;
  }

  public double mult(double numExterno){
    return num * numExterno;
  }

  public double div(double numExterno){
    if(numExterno != 0)
      return num / numExterno;
    else
      return num;
  }
}

