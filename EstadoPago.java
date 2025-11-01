class EstadoPago implements IEstadoPedido {
    public void pagar(Pedido pedido) {
        System.out.println("Erro: O pedido já foi pago.");
    }
    
    public void enviar(Pedido pedido) {
        System.out.println("Pedido enviado para entrega!");
        pedido.setEstado(new EstadoEnviado());
    }
    
    public void entregar(Pedido pedido) {
        System.out.println("Erro: O pedido precisa ser enviado antes de ser entregue.");
    }
    
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado. O valor será estornado.");
        pedido.setEstado(new EstadoCancelado());
    }
    
    public String getNome() {
        return "PAGO";
    }
}