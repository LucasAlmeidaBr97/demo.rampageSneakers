package br.com.rampageSneakers.demo.rampageSneakers.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncryption {
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public static String encryptPassword (String password){
        return encoder.encode(password);
    }
}
