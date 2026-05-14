# Descrição do app

Este é um app para gerenciar contas / lista de consumos de funcionários em um restaurante.

## Especificidades

- Cada funcionário tem uma conta.
- A conta consiste em gastos e valores a receber.
- A conta possui um valor total final. Este valor pode ser transformado em um gasto para a próxima conta do funcionário.
- As contas são (idealmente) semanais.
- Gastos podem ou não serem relativos a produtos cadastrados. No caso de o gasto ser de um produto, o valor do gasto tem um desconto da categoria do produto.
- Os produtos podem ser das seguintes categorias: Geladeira, Bar, Cozinha. Os descontos de cada categoria são, respectivamente, 50, 25 e 20 por cento.
- Funcionários podem ter mais de um gasto no mesmo dia. Podendo ser do mesmo tipo.
- A conta pode ser apresentada de maneira detalhada, mostrando os gastos e suas quantidades de cada dia; ou resumida, mostrando apenas quantidades totais (sem data).