package com.ejercicios.calculadora.model.api.request;

import lombok.*;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CalculateRequest {

    private String type;

    private List<Float> operands;

    private Float minuend;
    private List<Float> subtrahends;

    private Float dividend;
    private Float divisor;

    private Float radicand;

    private Float base;
    private Float exponent;
}