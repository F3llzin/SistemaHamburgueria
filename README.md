# Sistema de Gestão de Hamburgueria

## 1. Descrição do Sistema

Aplicação de console desenvolvida em Java para auxiliar no gerenciamento operacional de uma hamburgueria, utilizando armazenamento em memória (`ArrayList`) durante a execução. O sistema permite cadastrar e gerenciar itens do cardápio (hambúrgueres e bebidas) e clientes, montar pedidos com cálculo automático de adicionais e taxa de entrega (retirada no balcão ou delivery), controlar o ciclo de vida dos pedidos (`ABERTO`, `EM_PREPARO`, `CONCLUIDO` e `CANCELADO`) e emitir relatórios de faturamento e pedidos por situação, protegendo o sistema contra operações inválidas.

---

## 2. Roteiro de Uso

Ao iniciar o sistema, dados iniciais de clientes, itens do cardápio e pedidos em diferentes situações são carregados automaticamente para facilitar o uso e os testes.

### Fluxo Principal (Operação Completa)
1. **Consultar Cardápio e Clientes (Opções `2` e `6`):** Visualize os lanches, bebidas e clientes já cadastrados no sistema.
2. **Abrir um Novo Pedido (Opção `9`):** Informe um novo ID para o pedido, selecione o ID de um cliente cadastrado e escolha a modalidade de entrega (`1` para Retirada no Balcão ou `2` para Entrega Delivery).
3. **Adicionar Itens ao Pedido (Opção `10`):** Informe o ID do pedido aberto, o ID do item desejado e a quantidade. O sistema calcula automaticamente os adicionais do hambúrguer, o acréscimo de volume da bebida e o frete (isento acima de R$ 80,00).
4. **Consultar e Avançar Status do Pedido (Opções `11` e `13`):** Confira o resumo calculado do pedido e avance o status de `ABERTO` para `EM_PREPARO` e, em seguida, para `CONCLUIDO`.
5. **Visualizar Relatórios (Opções `14` e `15`):** Consulte o **Relatório de Faturamento** (soma apenas pedidos concluídos) e o **Relatório de Pedidos por Status**.

### Testes de Validação (Operações Inválidas Bloqueadas)
- **Item indisponível:** Na opção `10`, tente adicionar o item de **ID 3** (*X-Picanha Especial*, que inicia indisponível) a um pedido aberto; o sistema impedirá a inclusão.
- **Pedido vazio ou encerrado:** Na opção `13`, tente avançar um pedido sem itens ou tente alterar um pedido já `CONCLUIDO` ou `CANCELADO`; o sistema bloqueará a transição.
- **Exclusão de registros com vínculo:** Na opção `8`, tente remover o cliente de **ID 2** (*Bruno Souza*, que possui pedido `EM_PREPARO`), ou na opção `4` tente remover um item vinculado a algum pedido; o sistema impedirá a remoção.
