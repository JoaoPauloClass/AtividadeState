class Pedido {
    private IEstadoPedido estado;
    private String id;
    
    public Pedido(String id) {
        this.id = id;
        this.estado = new EstadoNovo(); // Estado inicial
        System.out.println("Pedido " + id + " criado no estado: " + estado.getNome());
    }
    
    public void setEstado(IEstadoPedido estado) {
        this.estado = estado;
        System.out.println("Estado atual: " + estado.getNome());
    }
    
    public void pagar() {
        estado.pagar(this);
    }
    
    public void enviar() {
        estado.enviar(this);
    }
    
    public void entregar() {
        estado.entregar(this);
    }
    
    public void cancelar() {
        estado.cancelar(this);
    }
    
    public String getEstado() {
        return estado.getNome();
    }
    
    public String getId() {
        return id;
    }
}