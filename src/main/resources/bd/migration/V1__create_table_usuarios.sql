CREATE TABLE usuarios (
                          id BIGSERIAL PRIMARY KEY,
                          nombre VARCHAR(50) NOT NULL,
                          email VARCHAR(100) NOT NULL UNIQUE,
                          password VARCHAR(255) NOT NULL,
                          edad INTEGER NOT NULL,
                          telefono VARCHAR(20)
);

CREATE INDEX idx_usuarios_email ON usuarios(email);