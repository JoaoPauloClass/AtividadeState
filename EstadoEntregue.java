class EstadoEntregue implements IEstadoPedido {
    public void pagar(Pedido pedido) {
        System.out.println("Erro: O pedido já foi pago e entregue.");
    }
    
    public void enviar(Pedido pedido) {
        System.out.println("Erro: O pedido já foi entregue.");
    }
    
    public void entregar(Pedido pedido) {
        System.out.println("Erro: O pedido já foi entregue.");
    }
    
    public void cancelar(Pedido pedido) {
        System.out.println("Erro: Não é possível cancelar um pedido já entregue.");
    }
    
    public String getNome() {
        return "ENTREGUE";
    }
}