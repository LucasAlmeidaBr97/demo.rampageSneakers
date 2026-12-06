package br.com.rampageSneakers.demo.rampageSneakers.products;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SneakerDTO {
    private Long id;
    @NotBlank
    private String productName;
    String productDetails;
    @Positive
    private BigDecimal productPrice;
    private String brand;
    private Gender gender;
    private String sole;
    private String material;
    private String suitableFor;
    private String type;
    private SneakerClosing sneakerClosing;
    private ShaftHeight shaftHeight;
}
