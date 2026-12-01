public class EntregaDelivery implements ModalidadeEntrega{
    private double taxaPadrao;
    private double valorMinimoIsencao;

    public EntregaDelivery() {
        this.taxaPadrao = 8.0;
        this.valorMinimoIsencao = 80.0;
    }

    @Override
    public double calcularTaxa(double subtotal) {
        if (subtotal >= valorMinimoIsencao || subtotal <= 0) {
            return 0.0;
        }
        return taxaPadrao;
    }

    @Override
    public String getDescricao() {return "Entrega Delivery";}
}
