import java.util.ArrayList;

public class HamburgueriaService {
    private ArrayList<ItemCardapio> cardapio = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public ArrayList<ItemCardapio> getCardapio() {
        return cardapio;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public boolean cadastrarItem(ItemCardapio item) {
        if (item == null || buscarItemPorId(item.getId()) != null) {
            return false;
        }
        cardapio.add(item);
        return true;
    }

    public ItemCardapio buscarItemPorId(int id) {
        for (ItemCardapio item : cardapio) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public boolean removerItem(int id) {
        ItemCardapio item = buscarItemPorId(id);
        if (item == null) {
            return false;
        }
        for (Pedido pedido : pedidos) {
            for (ItemPedido itemPedido : pedido.getItens()) {
                if (itemPedido.getItem() != null && itemPedido.getItem().getId() == id) {
                    return false;
                }
            }
        }
        cardapio.remove(item);
        return true;
    }

    public boolean cadastrarCliente(Cliente cliente) {
        if (cliente == null || buscarClientePorId(cliente.getId()) != null) {
            return false;
        }
        clientes.add(cliente);
        return true;
    }

    public Cliente buscarClientePorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public boolean removerCliente(int id) {
        Cliente cliente = buscarClientePorId(id);
        if (cliente == null) {
            return false;
        }
        for (Pedido pedido : pedidos) {
            if (pedido.getCliente() != null && pedido.getCliente().getId() == id) {
                StatusPedido st = pedido.getStatus();
                if (st == StatusPedido.ABERTO || st == StatusPedido.EM_PREPARO) {
                    return false;
                }
            }
        }
        clientes.remove(cliente);
        return true;
    }

    public boolean registrarPedido(Pedido pedido) {
        if (pedido == null || pedido.getCliente() == null || buscarPedidoPorId(pedido.getId()) != null) {
            return false;
        }
        pedidos.add(pedido);
        return true;
    }

    public Pedido buscarPedidoPorId(int id) {
        for (Pedido pedido : pedidos) {
            if (pedido.getId() == id) {
                return pedido;
            }
        }
        return null;
    }

    public String gerarRelatorioFaturamento() {
        int qtdConcluidos = 0;
        double totalFaturado = 0.0;
        for (Pedido pedido : pedidos) {
            if (pedido.getStatus() == StatusPedido.CONCLUIDO) {
                qtdConcluidos++;
                totalFaturado += pedido.calcularTotal();
            }
        }
        return String.format(
                "=== RELATÓRIO DE FATURAMENTO ===%nPedidos Concluídos: %d%nTotal Faturado: R$ %.2f",
                qtdConcluidos,
                totalFaturado
        );
    }

    public String gerarRelatorioPedidosPorStatus() {
        int abertos = 0;
        int emPreparo = 0;
        int concluidos = 0;
        int cancelados = 0;
        for (Pedido pedido : pedidos) {
            StatusPedido st = pedido.getStatus();
            if (st == StatusPedido.ABERTO) {
                abertos++;
            } else if (st == StatusPedido.EM_PREPARO) {
                emPreparo++;
            } else if (st == StatusPedido.CONCLUIDO) {
                concluidos++;
            } else if (st == StatusPedido.CANCELADO) {
                cancelados++;
            }
        }
        return String.format(
                "=== RELATÓRIO DE PEDIDOS POR STATUS ===%nABERTO: %d%nEM_PREPARO: %d%nCONCLUIDO: %d%nCANCELADO: %d%nTotal de Pedidos: %d",
                abertos,
                emPreparo,
                concluidos,
                cancelados,
                pedidos.size()
        );
    }
}