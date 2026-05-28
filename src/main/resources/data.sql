INSERT INTO tb_satelite
(nome, status, altitude, tipo, data_lancamento)
VALUES
    ('Sentinel-6', 'ATIVO', 1336, 'Oceanografico', '2024-01-10');

INSERT INTO tb_satelite
(nome, status, altitude, tipo, data_lancamento)
VALUES
    ('NOAA-20', 'ATIVO', 824, 'Climatico', '2023-06-15');

INSERT INTO tb_satelite
(nome, status, altitude, tipo, data_lancamento)
VALUES
    ('Jason-3', 'OPERACIONAL', 1330, 'Oceanico', '2022-09-01');

INSERT INTO tb_satelite
(nome, status, altitude, tipo, data_lancamento)
VALUES
    ('Aqua', 'ATIVO', 705, 'Ambiental', '2021-11-11');



INSERT INTO tb_evento
(tipo_evento, severidade, temperatura_mar, altura_ondas, risco, data_evento, satelite_id)
VALUES
    ('Tempestade Maritima', 9, 29.5, 5.2, 'CRITICO', '2025-05-10', 1);

INSERT INTO tb_evento
(tipo_evento, severidade, temperatura_mar, altura_ondas, risco, data_evento, satelite_id)
VALUES
    ('Elevacao Costeira', 7, 28.1, 4.3, 'ALTO', '2025-05-12', 2);

INSERT INTO tb_evento
(tipo_evento, severidade, temperatura_mar, altura_ondas, risco, data_evento, satelite_id)
VALUES
    ('Ressaca Oceanica', 5, 26.8, 3.1, 'MODERADO', '2025-05-15', 3);

INSERT INTO tb_evento
(tipo_evento, severidade, temperatura_mar, altura_ondas, risco, data_evento, satelite_id)
VALUES
    ('Tsunami Detectado', 10, 30.0, 8.7, 'EXTREMO', '2025-05-20', 4);