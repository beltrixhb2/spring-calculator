package com.ejercicios.calculadora.model.api.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Schema(description = "Objeto con el resultado y los detalles de la operación procesada")
public class CalculateResponse {

    @Schema(description = "Identificador único en base de datos", example = "1")
    private Long id;

    @Schema(description = "Tipo de operación realizada", example = "ADDITION")
    private String type;

    @Schema(description = "Operandos utilizados")
    private List<Float> operands;

    @Schema(description = "Minuendo utilizado")
    private Float minuend;

    @Schema(description = "Sustraendos utilizados")
    private List<Float> subtrahends;

    @Schema(description = "Dividendo utilizado")
    private Float dividend;

    @Schema(description = "Divisor utilizado")
    private Float divisor;

    @Schema(description = "Radicando utilizado")
    private Float radicand;

    @Schema(description = "Base utilizada")
    private Float base;

    @Schema(description = "Exponente utilizado")
    private Float exponent;

    @Schema(description = "Resultado final del cálculo", example = "15.7")
    private Float result;
}