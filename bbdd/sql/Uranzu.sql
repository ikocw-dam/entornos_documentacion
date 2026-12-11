CREATE DATABASE IF NOT EXISTS Uranzu;
USE Uranzu;

CREATE TABLE IF NOT EXISTS Ciudades (
    pais VARCHAR(50) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    CONSTRAINT PK_Ciudades PRIMARY KEY (pais, nombre)
);

CREATE TABLE IF NOT EXISTS Camioneros (
    idTrabajador INT AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(80) NOT NULL,
    fechaIngreso DATE NOT NULL,
    CONSTRAINT PK_Camioneros PRIMARY KEY (idTrabajador)
);

CREATE TABLE IF NOT EXISTS Camiones (
    matricula VARCHAR(10),
    modelo VARCHAR(50) NOT NULL,
    dimensiones VARCHAR(50),
    CONSTRAINT PK_Camiones PRIMARY KEY (matricula)
);

CREATE TABLE IF NOT EXISTS Viajes (
    idViaje INT AUTO_INCREMENT,
    fechaSalida DATE NOT NULL,
    horaSalida TIME NOT NULL,
    horaLlegada TIME,
    paisOrigen VARCHAR(50) NOT NULL,
    ciudadOrigen VARCHAR(100) NOT NULL,
    paisDestino VARCHAR(50) NOT NULL,
    ciudadDestino VARCHAR(100) NOT NULL,
    CONSTRAINT PK_Viajes PRIMARY KEY (idViaje),
    CONSTRAINT FK_Viajes_CiudadOrigen FOREIGN KEY (paisOrigen, ciudadOrigen) REFERENCES Ciudades(pais, nombre),
    CONSTRAINT FK_Viajes_CiudadDestino FOREIGN KEY (paisDestino, ciudadDestino) REFERENCES Ciudades(pais, nombre)
);

CREATE TABLE IF NOT EXISTS Paquetes (
    idPaquete INT AUTO_INCREMENT,
    peso DECIMAL(8,2) NOT NULL,
    dimensiones VARCHAR(50),
    infoRemitente VARCHAR(200),
    nombreDest VARCHAR(100) NOT NULL,
    direccionDest VARCHAR(200) NOT NULL,
    idTrabajador INT NOT NULL,
    CONSTRAINT PK_Paquetes PRIMARY KEY (idPaquete),
    CONSTRAINT chk_peso_positivo CHECK (peso > 0),
    CONSTRAINT FK_Paquetes_Camioneros FOREIGN KEY (idTrabajador) REFERENCES Camioneros(idTrabajador)
);

CREATE TABLE IF NOT EXISTS Camioneros_Camiones (
    idTrabajador INT NOT NULL,
    matricula VARCHAR(10) NOT NULL,
    fecha DATETIME NOT NULL,
    CONSTRAINT PK_Camioneros_Camiones PRIMARY KEY (idTrabajador, matricula, fecha),
    CONSTRAINT FK_Camioneros_Camiones_Camioneros FOREIGN KEY (idTrabajador) REFERENCES Camioneros(idTrabajador),
    CONSTRAINT FK_Camioneros_Camiones_Camiones FOREIGN KEY (matricula) REFERENCES Camiones(matricula)
);

CREATE TABLE IF NOT EXISTS Camiones_Viajes (
    matricula VARCHAR(10) NOT NULL,
    idViaje INT NOT NULL,
    CONSTRAINT PK_Camiones_Viajes PRIMARY KEY (matricula, idViaje),
    CONSTRAINT FK_Camiones_Viajes_Camiones FOREIGN KEY (matricula) REFERENCES Camiones(matricula),
    CONSTRAINT FK_Camiones_Viajes_Viajes FOREIGN KEY (idViaje) REFERENCES Viajes(idViaje)
);