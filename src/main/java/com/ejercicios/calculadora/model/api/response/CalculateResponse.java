package com.ejercicios.calculadora.model.api.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CalculateResponse {
    private Long id;
    private String type;

    private List<Float> operands;

    private Float minuend;
    private List<Float> subtrahends;

    private Float dividend;
    private Float divisor;

    private Float radicand;

    private Float base;
    private Float exponent;

    private Float result;

}
