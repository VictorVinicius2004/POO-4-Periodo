public class Bilheteria {
    public static void main(String[] args) {
        // Preço base inicial para o Ingresso
        Double precoBase = 50.0;

        // --- 1. Testando Ingresso Normal ---
        System.out.println("--- Ingresso Normal ---");
        
        // Ingresso Normal - Sem Pista
        Normal normalSemPista = new Normal(false, precoBase);
        System.out.println("Normal (sem pista): R$ " + normalSemPista.mostraValor());
        
        // Ingresso Normal - Com Pista (10% de adicional)
        Normal normalComPista = new Normal(true, precoBase);
        System.out.println("Normal (com pista): R$ " + normalComPista.mostraValor());

        // --- 2. Testando Ingresso VIP ---
        System.out.println("\n--- Ingresso VIP ---");
        
        // Valor adicional VIP
        Double adicionalVip = 30.0;
        
        // Ingresso VIP (Preço Base + Adicional)
        Vip ingressoVip = new Vip(adicionalVip, precoBase);
        System.out.println("VIP: R$ " + ingressoVip.mostraValor());
        
        // --- 3. Testando Camarote Inferior ---
        System.out.println("\n--- Camarote Inferior ---");

        // Preço VIP: 50.0 + 30.0 = 80.0
        
        // Camarote Inferior - Frontal (80.0 * 1.35)
        CamaroteInferior camaroteFrontal = new CamaroteInferior("frontal", adicionalVip, precoBase);
        System.out.println("Camarote Inferior (Frontal): R$ " + camaroteFrontal.mostraValor());
        System.out.println("Localização: " + camaroteFrontal.getLocalizacao()); // Exemplo de getter

        // Camarote Inferior - Lateral (80.0 * 1.2)
        CamaroteInferior camaroteLateral = new CamaroteInferior("Lateral", adicionalVip, precoBase);
        System.out.println("Camarote Inferior (Lateral): R$ " + camaroteLateral.mostraValor());
        
        // Camarote Inferior - Outra localização (80.0)
        CamaroteInferior camaroteOutro = new CamaroteInferior("Fundo", adicionalVip, precoBase);
        System.out.println("Camarote Inferior (Outro): R$ " + camaroteOutro.mostraValor());


        // --- 4. Testando Camarote Superior ---
        System.out.println("\n--- Camarote Superior ---");
        
        // Preço VIP: 50.0 + 30.0 = 80.0

        // Camarote Superior - Classe A (80.0 * 1.75)
        CamaroteSuperior camaroteA = new CamaroteSuperior('A', adicionalVip, precoBase);
        System.out.println("Camarote Superior (Classe A): R$ " + camaroteA.mostraValor());

        // Camarote Superior - Classe B (80.0 * 1.5)
        CamaroteSuperior camaroteB = new CamaroteSuperior('B', adicionalVip, precoBase);
        System.out.println("Camarote Superior (Classe B): R$ " + camaroteB.mostraValor());

        // Camarote Superior - Outra classe (80.0)
        CamaroteSuperior camaroteC = new CamaroteSuperior('C', adicionalVip, precoBase);
        System.out.println("Camarote Superior (Outra Classe): R$ " + camaroteC.mostraValor());

    }
}
