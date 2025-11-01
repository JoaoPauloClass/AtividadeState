class EstadoNovo implements IEstadoPedido {
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento confirmado!");
        pedido.setEstado(new EstadoPago());
    }
    
    public void enviar(Pedido pedido) {
        System.out.println("Erro: O pedido precisa ser pago antes de ser enviado.");
    }
    
    public void entregar(Pedido pedido) {
        System.out.println("Erro: O pedido precisa ser enviado antes de ser entregue.");
    }
    
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado.");
        pedido.setEstado(new EstadoCancelado());
    }
    
    public String getNome() {
        return "NOVO";
    }
}