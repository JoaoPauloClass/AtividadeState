class EstadoCancelado implements IEstadoPedido {
    public void pagar(Pedido pedido) {
        System.out.println("Erro: O pedido foi cancelado.");
    }
    
    public void enviar(Pedido pedido) {
        System.out.println("Erro: O pedido foi cancelado.");
    }
    
    public void entregar(Pedido pedido) {
        System.out.println("Erro: O pedido foi cancelado.");
    }
    
    public void cancelar(Pedido pedido) {
        System.out.println("Erro: O pedido já está cancelado.");
    }
    
    public String getNome() {
        return "CANCELADO";
    }
}