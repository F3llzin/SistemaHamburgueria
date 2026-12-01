import java.util.ArrayList;

public class Pedido {
    private int id;
    private Cliente cliente;
    private ArrayList<ItemPedido> itens = new ArrayList<>();
    private StatusPedido status;
    private ModalidadeEntrega entrega;

    public Pedido(int id, Cliente cliente, ModalidadeEntrega entrega) {
        this.id = id;
        this.cliente = cliente;
        this.entrega = entrega != null ? entrega : new RetiradaBalcao();
        this.status = StatusPedido.ABERTO;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public ModalidadeEntrega getEntrega() {
        return entrega;
    }

    public boolean adicionarItem(ItemCardapio item, int quantidade) {
        if (status != StatusPedido.ABERTO || item == null || !item.isDisponivel() || quantidade <= 0) {
            return false;
        }
        itens.add(new ItemPedido(quantidade, item));
        return true;
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemPedido itemPedido : itens) {
            subtotal += itemPedido.calcularSubtotal();
        }
        return subtotal;
    }

    public double calcularTotal() {
        if (itens.isEmpty()) {
            return 0.0;
        }
        double subtotal = calcularSubtotal();
        return subtotal + entrega.calcularTaxa(subtotal);
    }

    public boolean avancarStatus() {
        if (status == StatusPedido.ABERTO) {
            if (itens.isEmpty()) {
                return false;
            }
            status = StatusPedido.EM_PREPARO;
            return true;
        }
        if (status == StatusPedido.EM_PREPARO) {
            status = StatusPedido.CONCLUIDO;
            return true;
        }
        return false;
    }

    public boolean cancelar() {
        if (status == StatusPedido.ABERTO || status == StatusPedido.EM_PREPARO) {
            status = StatusPedido.CANCELADO;
            return true;
        }
        return false;
    }
}