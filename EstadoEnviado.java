class EstadoEnviado implements IEstadoPedido {
    public void pagar(Pedido pedido) {
        System.out.println("Erro: O pedido já foi pago.");
    }
    
    public void enviar(Pedido pedido) {
        System.out.println("Erro: O pedido já foi enviado.");
    }
    
    public void entregar(Pedido pedido) {
        System.out.println("Pedido entregue ao cliente!");
        pedido.setEstado(new EstadoEntregue());
    }
    
    public void cancelar(Pedido pedido) {
        System.out.println("Erro: Não é possível cancelar um pedido já enviado.");
    }
    
    public String getNome() {
        return "ENVIADO";
    }
}