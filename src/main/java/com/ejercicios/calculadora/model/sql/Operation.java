package com.ejercicios.calculadora.model.sql;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "operations")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Operation {

    public enum OperationType {
        ADDITION, MULTIPLICATION, SUBTRACTION, DIVISION, ROOT, POWER
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private OperationType type;

    @ElementCollection
    private List<Float> operands;

    private Float minuend;

    @ElementCollection
    private List<Float> substrahends;

    private Float dividend;
    private Float divisor;
    private Float radicand;
    private Float base;
    private Float exponent;

    private Float result;
}