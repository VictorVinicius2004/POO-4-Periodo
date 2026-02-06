public class SistemaEmpresa {
    public static void main(String[] args) {

        //Criando um gerente
        Funcionario gerente = new Gerente("qwerty123","Carlos",8000);

        //Criando um vendedor (40 vendas)
        Funcionario vendedor = new Vendedor(40,"Ana",3000);

        // Exibindo informações do gerente
        System.out.println("=== GERENTE ===");
        System.out.println("Nome: " + gerente.getNome());
        System.out.println("Salário base: R$ " + gerente.getSalario());
        System.out.println("Bônus: R$ " + gerente.calcularBonus());
        System.out.println("Salário final: R$ " + gerente.calcularSalarioFinal());

        System.out.println();

        // Exibindo informações do vendedor
        System.out.println("=== VENDEDOR ===");
        System.out.println("Nome: " + vendedor.getNome());
        System.out.println("Salário base: R$ " + vendedor.getSalario());
        System.out.println("Bônus: R$ " + vendedor.calcularBonus());
        System.out.println("Salário final: R$ " + vendedor.calcularSalarioFinal());
    }
}

