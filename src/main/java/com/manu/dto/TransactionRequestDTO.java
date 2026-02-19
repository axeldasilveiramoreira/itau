package com.manu.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;



@Schema(description = "Dados de uma transação financeira") //SWAGGER
public record TransactionRequestDTO(

   @Schema(description = "Valor da transação (deve ser >= 0)", example = "123.45")//SWAGGER
   @NotNull(message = "O campo 'valor' é obrigatório")
   @PositiveOrZero(message = "O campo 'valor' deve ser igual ou maior que zero")
   BigDecimal valor,

   @Schema(description = "Data e hora da transação no padrão ISO 8601", example = "2020-08-07T12:34:56.789-03:00")//SWAGGER
   @NotNull(message = "O campo 'dataHora' é obrigatório")
   @PastOrPresent(message = "O campo 'dataHora' não pode ser uma data futura")
   OffsetDateTime dataHora
)    
{}
