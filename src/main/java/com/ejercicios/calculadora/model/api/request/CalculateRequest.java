package com.ejercicios.calculadora.model.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Objeto con los datos de entrada para realizar un cálculo")
public class CalculateRequest {

    @Schema(description = "Tipo de operación", example = "ADDITION",
            allowableValues = {"ADDITION", "SUBTRACTION", "MULTIPLICATION", "DIVISION", "ROOT", "POWER"})
    private String type;

    @Schema(description = "Lista de números para suma o multiplicación", example = "[10.5, 5.2]")
    private List<Float> operands;

    @Schema(description = "Número inicial para la resta", example = "100.0")
    private Float minuend;

    @Schema(description = "Números a restar del minuendo", example = "[20.0, 10.5]")
    private List<Float> subtrahends;

    @Schema(description = "Número a dividir", example = "50.0")
    private Float dividend;

    @Schema(description = "Número por el cual se divide", example = "2.0")
    private Float divisor;

    @Schema(description = "Número al que se le aplica la raíz", example = "25.0")
    private Float radicand;

    @Schema(description = "Número base de la potencia", example = "2.0")
    private Float base;

    @Schema(description = "Exponente de la potencia", example = "3.0")
    private Float exponent;
}