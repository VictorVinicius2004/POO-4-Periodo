public class Retangulo {
    int largura, comprimento;

    public int perimetro(){
        return largura*2+comprimento*2;
    }

    public int area(){
        return largura*comprimento;
    }

    public void printVertical(){
        for(int i=0; i<comprimento; i++){
            for(int j=0; j<largura; j++)
                System.out.print("* ");
            System.out.printf("\n");
        }
    }

    public void printHorizontal(){
        for(int i=0; i<largura; i++){
            for(int j=0; j<comprimento; j++)
                System.out.print("* ");
            System.out.printf("\n");
        }
    }
}

