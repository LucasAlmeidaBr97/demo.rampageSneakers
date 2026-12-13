package br.com.rampageSneakers.demo.rampageSneakers.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDataRegistration {
    private Long id;
    @NotBlank
    private String login;
    @NotBlank
    private String password;
}
