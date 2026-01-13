package org.proyecto.usuarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UsuariosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(UsuariosApiApplication.class, args);
        System.out.println("*** Proyecto Usuarios Iniciado ***");
    }
}
