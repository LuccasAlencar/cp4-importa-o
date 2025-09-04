-- Arquivo data.sql - Dados iniciais para o sistema de importações
-- Este arquivo deve ser colocado em: src/main/resources/data.sql

-- Inserindo dados de exemplo para importações
INSERT INTO importacoes (descricao, origem, status, data_entrada) VALUES
('Importação de equipamentos eletrônicos - smartphones, tablets e acessórios para revenda no mercado nacional', 'China', 'Concluída', '2024-08-15 09:30:00'),

('Lote de maquinário industrial para linha de produção - incluindo tornos CNC e fresadoras automatizadas', 'Alemanha', 'Concluída', '2024-08-20 14:15:00'),

('Importação de componentes automotivos - peças para montadoras nacionais incluindo motor, câmbio e sistema de freios', 'Japão', 'Em Andamento', '2024-08-25 11:45:00'),

('Produtos farmacêuticos e medicamentos especializados para tratamento oncológico', 'Estados Unidos', 'Em Andamento', '2024-09-01 08:20:00'),

('Tecidos e materiais têxteis para indústria de confecção - algodão, poliéster e fibras sintéticas', 'Coreia do Sul', 'Pendente', '2024-09-02 16:10:00'),

('Importação de vinhos finos e bebidas premium para distribuidoras especializadas', 'França', 'Pendente', '2024-09-03 10:00:00'),

('Equipamentos médicos hospitalares - ventiladores, monitores cardíacos e equipamentos de UTI', 'Alemanha', 'Concluída', '2024-08-10 13:25:00'),

('Componentes eletrônicos para indústria de informática - processadores, memórias RAM e placas-mãe', 'China', 'Em Andamento', '2024-08-28 15:40:00'),

('Maquinário agrícola e equipamentos para irrigação - tratores, colheitadeiras e sistemas de aspersão', 'Estados Unidos', 'Pendente', '2024-09-04 09:15:00'),

('Produtos químicos industriais para setor petroquímico - solventes, catalisadores e aditivos especiais', 'Alemanha', 'Cancelada', '2024-08-18 12:30:00'),

('Importação de materiais de construção especializados - cimento Portland, aço estrutural e vidros temperados', 'Itália', 'Concluída', '2024-08-22 07:50:00'),

('Equipamentos de energia renovável - painéis solares, inversores e sistemas de armazenamento', 'China', 'Em Andamento', '2024-08-30 14:20:00'),

('Produtos alimentícios gourmet e especiarias premium para redes de restaurantes', 'França', 'Pendente', '2024-09-03 11:30:00'),

('Componentes para indústria aeroespacial - ligas metálicas especiais e materiais compostos', 'Estados Unidos', 'Pendente', '2024-09-04 16:45:00'),

('Máquinas e equipamentos para indústria têxtil - teares automáticos e equipamentos de tingimento', 'Itália', 'Concluída', '2024-08-12 10:15:00');

-- Comentário sobre os dados inseridos:
-- Total: 15 importações
-- Status: 5 Concluídas, 4 Em Andamento, 5 Pendentes, 1 Cancelada
-- Origens: China (3), Alemanha (3), Estados Unidos (3), França (2), Itália (2), Japão (1), Coreia do Sul (1)
-- Datas: Distribuídas entre agosto e setembro de 2024