-- Inserindo categorias existentes
-- A princípio são apenas as três mesmo
INSERT INTO Categoria (nome, desconto) 
 VALUES
 ('cozinha', 0.2),
 ('bar', 0.25),
 ('geladeira', 0.5)
;

-- Inserindo produtos da cozinha
INSERT INTO Produto (nome, preco, categoria)
VALUES
('burguer', 22.5, 1),
('salada', 24.75, 1),
('bacon', 24.75, 1),
('bacon salada', 26.5, 1),
('melt', 28.9, 1),
('coalho', 28.9, 1),
('americano', 28.9, 1),
('campeao', 30.2, 1),
('batata', 15, 1)
;

INSERT INTO Produto (nome, preco, categoria)
VALUES
('caipirinha', 18, 2),
('mojito', 21.5, 2),
('cuba libre', 12.9, 2),
('dose tequila', 8.9, 2)
;

INSERT INTO Produto (nome, preco, categoria)
VALUES
('refri', 5, 3),
('cerveja', 10, 3)
;

INSERT INTO Funcionario (nome, telefone)
VALUES
('joao',  '21966669999'),
('luis',  '16994050820'),
('ana',   '65974312251'),
('carla',  '16924640434')
;

INSERT INTO Consumo (funcionario, produto, dia, quantidade)
VALUES
(1, 1, '2001-01-02', 1),
(2, 9, '2025-12-02', 2),
(3, 4, '2025-12-02', 1),
(3, 14, '2025-12-02', 2),
(2, 9, '2025-12-05', 1),
(4, 10, '2025-12-02', 1),
(4, 10, '2025-12-03', 1),
(4, 10, '2025-12-05', 1)
;

INSERT INTO Despesa (funcionario, dia, descricao, valor)
VALUES
(1, '2025-11-30', 'pastel', 35),
(2, '2025-12-02', 'morango', 19),
(4, '2025-12-02', 'morango', 19)
;