package com.example.springbatch.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesDTO {

    private Long saleId;
    private Long productId;
    private Long customerId;
    private String saleDate;
    private BigDecimal saleAmount;
    private String storeLocation;
    private String country;
}