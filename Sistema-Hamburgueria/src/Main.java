import java.util.Scanner;

public class Main {
    private static HamburgueriaService service = new HamburgueriaService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        carregarDadosIniciais();
        exibirMenu();
        scanner.close();
    }

    public static void carregarDadosIniciais() {
        Cliente c1 = new Cliente(1, "Ana Silva", "(83) 99911-2233", "Rua das Flores, 120");
        Cliente c2 = new Cliente(2, "Bruno Souza", "(83) 98844-5566", "Av. Epitácio Pessoa, 450");
        Cliente c3 = new Cliente(3, "Carla Mendes", "(83) 99777-8899", "Rua Projetada, 85");
        service.cadastrarCliente(c1);
        service.cadastrarCliente(c2);
        service.cadastrarCliente(c3);

        Hamburguer h1 = new Hamburguer(1, "X-Burger Clássico", 22.0, "Ao ponto", 0);
        Hamburguer h2 = new Hamburguer(2, "X-Bacon Duplo", 30.0, "Mal passada", 2);
        Hamburguer h3 = new Hamburguer(3, "X-Picanha Especial", 36.0, "Ao ponto", 1);
        h3.alternarDisponibilidade();

        Bebida b1 = new Bebida(4, "Refrigerante Lata", 6.0, 350, true);
        Bebida b2 = new Bebida(5, "Suco Natural Jarra", 12.0, 600, true);

        service.cadastrarItem(h1);
        service.cadastrarItem(h2);
        service.cadastrarItem(h3);
        service.cadastrarItem(b1);
        service.cadastrarItem(b2);

        Pedido p1 = new Pedido(1, c1, new EntregaDelivery());
        p1.adicionarItem(h2, 2);
        p1.adicionarItem(b2, 1);
        p1.avancarStatus();
        p1.avancarStatus();
        service.registrarPedido(p1);

        Pedido p2 = new Pedido(2, c2, new RetiradaBalcao());
        p2.adicionarItem(h1, 1);
        p2.adicionarItem(b1, 1);
        p2.avancarStatus();
        service.registrarPedido(p2);

        Pedido p3 = new Pedido(3, c3, new EntregaDelivery());
        p3.adicionarItem(h1, 1);
        p3.cancelar();
        service.registrarPedido(p3);
    }

    public static void exibirMenu() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n==========================================");
            System.out.println("       SISTEMA DE GESTÃO HAMBURGUERIA     ");
            System.out.println("==========================================");
            System.out.println("1. Cadastrar Item no Cardápio");
            System.out.println("2. Listar Cardápio");
            System.out.println("3. Atualizar Item / Alternar Disponibilidade");
            System.out.println("4. Remover Item do Cardápio");
            System.out.println("5. Cadastrar Cliente");
            System.out.println("6. Listar Clientes");
            System.out.println("7. Atualizar Cliente");
            System.out.println("8. Remover Cliente");
            System.out.println("9. Abrir Novo Pedido");
            System.out.println("10. Adicionar Item ao Pedido");
            System.out.println("11. Consultar Detalhes de um Pedido");
            System.out.println("12. Listar Todos os Pedidos");
            System.out.println("13. Avançar Status ou Cancelar Pedido");
            System.out.println("14. Relatório de Faturamento");
            System.out.println("15. Relatório de Pedidos por Status");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    cadastrarItemMenu();
                    break;
                case 2:
                    listarCardapioMenu();
                    break;
                case 3:
                    atualizarItemMenu();
                    break;
                case 4:
                    removerItemMenu();
                    break;
                case 5:
                    cadastrarClienteMenu();
                    break;
                case 6:
                    listarClientesMenu();
                    break;
                case 7:
                    atualizarClienteMenu();
                    break;
                case 8:
                    removerClienteMenu();
                    break;
                case 9:
                    abrirPedidoMenu();
                    break;
                case 10:
                    adicionarItemPedidoMenu();
                    break;
                case 11:
                    consultarPedidoMenu();
                    break;
                case 12:
                    listarPedidosMenu();
                    break;
                case 13:
                    alterarStatusPedidoMenu();
                    break;
                case 14:
                    System.out.println("\n" + service.gerarRelatorioFaturamento());
                    break;
                case 15:
                    System.out.println("\n" + service.gerarRelatorioPedidosPorStatus());
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarItemMenu() {
        System.out.println("Tipo de item (1 - Hambúrguer | 2 - Bebida): ");
        int tipo = lerInteiro();
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo inválido.");
            return;
        }
        System.out.print("ID do item: ");
        int id = lerInteiro();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Preço base: ");
        double precoBase = lerDouble();

        if (nome.trim().isEmpty() || precoBase <= 0) {
            System.out.println("Dados inválidos: nome obrigatório e preço deve ser maior que zero.");
            return;
        }

        ItemCardapio novoItem;
        if (tipo == 1) {
            System.out.print("Ponto da carne: ");
            String ponto = scanner.nextLine();
            System.out.print("Quantidade de adicionais: ");
            int adicionais = lerInteiro();
            if (ponto.trim().isEmpty() || adicionais < 0) {
                System.out.println("Dados inválidos para hambúrguer.");
                return;
            }
            novoItem = new Hamburguer(id, nome, precoBase, ponto, adicionais);
        } else {
            System.out.print("Volume (ml): ");
            int volume = lerInteiro();
            System.out.print("Está gelada? (1 - Sim | 2 - Não): ");
            int geladaOp = lerInteiro();
            if (volume <= 0 || (geladaOp != 1 && geladaOp != 2)) {
                System.out.println("Dados inválidos para bebida.");
                return;
            }
            novoItem = new Bebida(id, nome, precoBase, volume, geladaOp == 1);
        }

        if (service.cadastrarItem(novoItem)) {
            System.out.println("Item cadastrado com sucesso!");
        } else {
            System.out.println("Falha ao cadastrar: ID já existente.");
        }
    }

    private static void listarCardapioMenu() {
        System.out.println("\n=== CARDÁPIO ===");
        if (service.getCardapio().isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }
        for (ItemCardapio item : service.getCardapio()) {
            String statusTexto = item.isDisponivel() ? "DISPONÍVEL" : "INDISPONÍVEL";
            String detalhes = "";
            if (item instanceof Hamburguer) {
                Hamburguer h = (Hamburguer) item;
                detalhes = " | Ponto: " + h.getPontoCarne() + " | Adicionais: " + h.getQtdAdicionais();
            } else if (item instanceof Bebida) {
                Bebida b = (Bebida) item;
                detalhes = " | Volume: " + b.getVolumeMl() + "ml | " + (b.isGelada() ? "Gelada" : "Natural");
            }
            System.out.printf(
                    "ID: %d | %s | Base: R$ %.2f | Final: R$ %.2f | %s%s%n",
                    item.getId(),
                    item.getNome(),
                    item.getPrecoBase(),
                    item.calcularPrecoFinal(),
                    statusTexto,
                    detalhes
            );
        }
    }

    private static void atualizarItemMenu() {
        System.out.print("Informe o ID do item: ");
        int id = lerInteiro();
        ItemCardapio item = service.buscarItemPorId(id);
        if (item == null) {
            System.out.println("Item não encontrado.");
            return;
        }
        System.out.println("1. Alterar Nome");
        System.out.println("2. Alterar Preço Base");
        System.out.println("3. Alternar Disponibilidade (Ativar/Pausar)");
        System.out.print("Escolha: ");
        int op = lerInteiro();

        if (op == 1) {
            System.out.print("Novo nome: ");
            String novoNome = scanner.nextLine();
            System.out.println(item.setNome(novoNome) ? "Nome atualizado!" : "Nome inválido.");
        } else if (op == 2) {
            System.out.print("Novo preço base: ");
            double novoPreco = lerDouble();
            System.out.println(item.setPrecoBase(novoPreco) ? "Preço atualizado!" : "Preço inválido.");
        } else if (op == 3) {
            item.alternarDisponibilidade();
            System.out.println("Disponibilidade alterada para: " + (item.isDisponivel() ? "DISPONÍVEL" : "INDISPONÍVEL"));
        } else {
            System.out.println("Opção inválida.");
        }
    }

    private static void removerItemMenu() {
        System.out.print("Informe o ID do item a remover: ");
        int id = lerInteiro();
        if (service.removerItem(id)) {
            System.out.println("Item removido do cardápio.");
        } else {
            System.out.println("Não foi possível remover: item inexistente ou já vinculado a um pedido.");
        }
    }

    private static void cadastrarClienteMenu() {
        System.out.print("ID do cliente: ");
        int id = lerInteiro();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        if (nome.trim().isEmpty() || telefone.trim().isEmpty()) {
            System.out.println("Nome e telefone são obrigatórios.");
            return;
        }

        Cliente cliente = new Cliente(id, nome, telefone, endereco);
        if (service.cadastrarCliente(cliente)) {
            System.out.println("Cliente cadastrado com sucesso!");
        } else {
            System.out.println("Falha ao cadastrar: ID já existente.");
        }
    }

    private static void listarClientesMenu() {
        System.out.println("\n=== CLIENTES ===");
        if (service.getClientes().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (Cliente c : service.getClientes()) {
            System.out.printf(
                    "ID: %d | Nome: %s | Tel: %s | Endereço: %s%n",
                    c.getId(),
                    c.getNome(),
                    c.getTelefone(),
                    c.getEndereco()
            );
        }
    }

    private static void atualizarClienteMenu() {
        System.out.print("Informe o ID do cliente: ");
        int id = lerInteiro();
        Cliente c = service.buscarClientePorId(id);
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();
        System.out.print("Novo telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Novo endereço: ");
        String endereco = scanner.nextLine();

        boolean nomeOk = c.setNome(nome);
        boolean telOk = c.setTelefone(telefone);
        c.setEndereco(endereco);

        if (nomeOk && telOk) {
            System.out.println("Cliente atualizado com sucesso!");
        } else {
            System.out.println("Dados inválidos mantidos com valores anteriores.");
        }
    }

    private static void removerClienteMenu() {
        System.out.print("Informe o ID do cliente a remover: ");
        int id = lerInteiro();
        if (service.removerCliente(id)) {
            System.out.println("Cliente removido com sucesso.");
        } else {
            System.out.println("Não foi possível remover: cliente inexistente ou possui pedido ABERTO/EM_PREPARO.");
        }
    }

    private static void abrirPedidoMenu() {
        System.out.print("ID do novo pedido: ");
        int idPedido = lerInteiro();
        System.out.print("ID do cliente: ");
        int idCliente = lerInteiro();
        Cliente cliente = service.buscarClientePorId(idCliente);
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        System.out.print("Modalidade de entrega (1 - Retirada no Balcão | 2 - Entrega Delivery): ");
        int mod = lerInteiro();
        ModalidadeEntrega entrega;
        if (mod == 1) {
            entrega = new RetiradaBalcao();
        } else if (mod == 2) {
            entrega = new EntregaDelivery();
        } else {
            System.out.println("Modalidade inválida.");
            return;
        }

        Pedido pedido = new Pedido(idPedido, cliente, entrega);
        if (service.registrarPedido(pedido)) {
            System.out.println("Pedido #" + idPedido + " aberto com sucesso!");
        } else {
            System.out.println("Falha ao abrir pedido: ID já existente.");
        }
    }

    private static void adicionarItemPedidoMenu() {
        System.out.print("ID do pedido: ");
        int idPedido = lerInteiro();
        Pedido pedido = service.buscarPedidoPorId(idPedido);
        if (pedido == null) {
            System.out.println("Pedido não encontrado.");
            return;
        }
        System.out.print("ID do item do cardápio: ");
        int idItem = lerInteiro();
        ItemCardapio item = service.buscarItemPorId(idItem);
        if (item == null) {
            System.out.println("Item não encontrado.");
            return;
        }
        System.out.print("Quantidade: ");
        int qtd = lerInteiro();

        if (pedido.adicionarItem(item, qtd)) {
            System.out.println("Item adicionado ao pedido!");
        } else {
            System.out.println("Operação bloqueada: verifique se o pedido está ABERTO, se o item está DISPONÍVEL e se a quantidade é válida.");
        }
    }

    private static void consultarPedidoMenu() {
        System.out.print("ID do pedido: ");
        int idPedido = lerInteiro();
        Pedido p = service.buscarPedidoPorId(idPedido);
        if (p == null) {
            System.out.println("Pedido não encontrado.");
            return;
        }
        System.out.println("\n=== DETALHES DO PEDIDO #" + p.getId() + " ===");
        System.out.println("Cliente: " + p.getCliente().getNome());
        System.out.println("Status: " + p.getStatus());
        System.out.println("Entrega: " + p.getEntrega().getDescricao());
        System.out.println("Itens:");
        if (p.getItens().isEmpty()) {
            System.out.println("  (Nenhum item adicionado)");
        } else {
            for (ItemPedido ip : p.getItens()) {
                System.out.printf(
                        "  - %s | Qtd: %d | Unitário: R$ %.2f | Subtotal: R$ %.2f%n",
                        ip.getItem().getNome(),
                        ip.getQuantidade(),
                        ip.getPrecoUnitarioRegistrado(),
                        ip.calcularSubtotal()
                );
            }
        }
        double subtotal = p.calcularSubtotal();
        double taxa = p.getItens().isEmpty() ? 0.0 : p.getEntrega().calcularTaxa(subtotal);
        System.out.printf("Subtotal Itens: R$ %.2f%n", subtotal);
        System.out.printf("Taxa de Entrega: R$ %.2f%n", taxa);
        System.out.printf("Total Final: R$ %.2f%n", p.calcularTotal());
    }

    private static void listarPedidosMenu() {
        System.out.println("\n=== LISTA DE PEDIDOS ===");
        if (service.getPedidos().isEmpty()) {
            System.out.println("Nenhum pedido registrado.");
            return;
        }
        for (Pedido p : service.getPedidos()) {
            System.out.printf(
                    "Pedido #%d | Cliente: %s | Status: %s | Entrega: %s | Total: R$ %.2f%n",
                    p.getId(),
                    p.getCliente().getNome(),
                    p.getStatus(),
                    p.getEntrega().getDescricao(),
                    p.calcularTotal()
            );
        }
    }

    private static void alterarStatusPedidoMenu() {
        System.out.print("ID do pedido: ");
        int idPedido = lerInteiro();
        Pedido p = service.buscarPedidoPorId(idPedido);
        if (p == null) {
            System.out.println("Pedido não encontrado.");
            return;
        }
        System.out.println("Status atual: " + p.getStatus());
        System.out.println("1. Avançar Status (ABERTO -> EM_PREPARO -> CONCLUIDO)");
        System.out.println("2. Cancelar Pedido");
        System.out.print("Escolha: ");
        int op = lerInteiro();

        if (op == 1) {
            if (p.avancarStatus()) {
                System.out.println("Status atualizado para: " + p.getStatus());
            } else {
                System.out.println("Transição bloqueada: pedido vazio ou já finalizado/cancelado.");
            }
        } else if (op == 2) {
            if (p.cancelar()) {
                System.out.println("Pedido cancelado com sucesso.");
            } else {
                System.out.println("Cancelamento bloqueado: pedido já concluído ou cancelado.");
            }
        } else {
            System.out.println("Opção inválida.");
        }
    }

    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Digite um número inteiro válido: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static double lerDouble() {
        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.print("Digite um valor numérico válido: ");
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}