# Modelo Relacional

Este foi o modelo relacional obtido através do diagrama ER planejado.

> Categoria = { <ins>ID</ins>, nome, desconto }

> Produto = { <ins>ID</ins>, nome, valor, Categoria(FK) }

> Funcionário = { <ins>ID</ins>, nome, telefone }

> Consumo = { <ins>Funcionário(FK)</ins>, <ins>Produto(FK)</ins>, <ins>Data</ins>, quantidade, valor }

> Outras Despesas = {<ins>Funcionário(FK)</ins>, <ins>Data</ins>, <ins>Descrição</ins>, valor, tipo}