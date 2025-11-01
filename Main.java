public class Main {
    public static void main(String[] args) {
        System.out.println("=== Teste 1: Fluxo Normal ===");
        Pedido pedido1 = new Pedido("#001");
        pedido1.pagar();
        pedido1.enviar();
        pedido1.entregar();
        
        System.out.println("\n=== Teste 2: Tentando ações inválidas ===");
        Pedido pedido2 = new Pedido("#002");
        pedido2.enviar(); // Erro: não foi pago
        pedido2.pagar();
        pedido2.pagar(); // Erro: já foi pago
        
        System.out.println("\n=== Teste 3: Cancelamento ===");
        Pedido pedido3 = new Pedido("#003");
        pedido3.cancelar(); // Cancela antes de pagar
        pedido3.pagar(); // Erro: foi cancelado
        
        System.out.println("\n=== Teste 4: Tentando cancelar após envio ===");
        Pedido pedido4 = new Pedido("#004");
        pedido4.pagar();
        pedido4.enviar();
        pedido4.cancelar(); // Erro: já foi enviado
    }
}