package com.aluracursos.forohub.domain.topico;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Generador {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("$2a$10$jhZl03pOtS8LXtv7fwAB/e4y/ODYIAFB10HFk5pU9KLGstvK6HEtqZ");
        System.out.println(encoder.encode("nayinayi"));
    }
}