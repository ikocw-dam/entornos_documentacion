USE Uranzu;

-- 1. Ciudades (tabla padre)
INSERT INTO Ciudades (pais, nombre) VALUES
('España', 'Irún'),
('España', 'Madrid'),
('España', 'Barcelona'),
('Francia', 'Bayona'),
('Francia', 'París');

-- 2. Camioneros (tabla padre)
INSERT INTO Camioneros (nombre, apellido, fechaIngreso) VALUES
('Iker', 'Etxebarria', '2021-03-15'),
('Ane', 'Mendizabal', '2022-07-01'),
('Unai', 'Zubizarreta', '2023-11-10');

-- 3. Camiones (tabla padre)
INSERT INTO Camiones (matricula, modelo, dimensiones) VALUES
('1234-KLM', 'Volvo FH16', '13.6m x 2.5m x 4.0m'),
('5678-MNP', 'Scania R450', '13.6m x 2.5m x 3.9m'),
('9012-QRS', 'Mercedes-Benz Actros', '12.0m x 2.4m x 3.8m');

-- 4. Viajes (depende de Ciudades)
INSERT INTO Viajes (fechaSalida, horaSalida, horaLlegada, paisOrigen, ciudadOrigen, paisDestino, ciudadDestino) VALUES
('2026-11-10', '06:30:00', '12:15:00', 'España', 'Irún', 'España', 'Madrid'),
('2026-11-11', '08:00:00', '16:45:00', 'España', 'Irún', 'Francia', 'París'),
('2026-11-12', '07:15:00', NULL, 'España', 'Barcelona', 'Francia', 'Bayona');

-- 5. Paquetes (depende de Camioneros; peso > 0)
INSERT INTO Paquetes (peso, dimensiones, infoRemitente, nombreDest, direccionDest, idTrabajador) VALUES
(125.50, '1.2m x 0.8m x 1.0m', 'Logística Bidasoa S.L.', 'Distribuciones Centro S.A.', 'Calle Alcalá 210, Madrid', 1),
(42.00, '0.6m x 0.5m x 0.4m', 'Industrias Gipuzkoa', 'Pierre Moreau', '14 Rue de Rivoli, París', 2),
(310.75, '2.0m x 1.2m x 1.5m', 'Componentes Norte', 'Atelier Basque', '8 Avenue du Maréchal Foch, Bayona', 3);

-- 6. Asignación Camioneros - Camiones (depende de Camioneros y Camiones)
INSERT INTO Camioneros_Camiones (idTrabajador, matricula, fecha) VALUES
(1, '1234-KLM', '2026-11-10 06:00:00'),
(2, '5678-MNP', '2026-11-11 07:30:00'),
(3, '9012-QRS', '2026-11-12 07:00:00');

-- 7. Asignación Camiones - Viajes (depende de Camiones y Viajes)
INSERT INTO Camiones_Viajes (matricula, idViaje) VALUES
('1234-KLM', 1),
('5678-MNP', 2),
('9012-QRS', 3);