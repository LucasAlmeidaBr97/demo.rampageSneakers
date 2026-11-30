package br.com.rampageSneakers.demo.rampageSneakers.products;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;


public record SneakerCreateRequestDTO(

                @NotBlank 
                String productName,
                String productDetails,
                @Positive 
                BigDecimal productPrice,
                String brand,
                Gender gender,
                String sole,
                String material,
                String suitableFor,
                String type,
                SneakerClosing sneakerClosing,
                ShaftHeight shaftHeight) {
}
