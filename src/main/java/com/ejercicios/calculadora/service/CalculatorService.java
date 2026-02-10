package com.ejercicios.calculadora.service;

import com.ejercicios.calculadora.data.OperationRepository;
import com.ejercicios.calculadora.model.sql.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CalculatorService {
    private final OperationRepository repository;

    public Operation PerformAddition(List<Float> operands) {
        if (operands == null || operands.isEmpty()) {
            throw new IllegalArgumentException("La lista de operandos no puede estar vacía.");
        }

        float total = 0;
        for (Float operand : operands) {
            total = total + operand;
        }

        Operation operation = Operation.builder()
                .type(Operation.OperationType.ADDITION)
                .operands(operands)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformMultiplication(List<Float> operands) {
        if (operands == null || operands.isEmpty()) {
            throw new IllegalArgumentException("La lista de operandos no puede estar vacía.");
        }

        float total = 1;
        for (Float operand : operands) {
            total = total * operand;
        }

        Operation operation = Operation.builder()
                .type(Operation.OperationType.MULTIPLICATION)
                .operands(operands)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformSubtraction(Float minuend, List<Float> subtrahends) {
        if (minuend == null || subtrahends == null || subtrahends.isEmpty()) {
            throw new IllegalArgumentException("Se requiere un minuendo y una lista de sustraendos.");
        }

        float total = minuend;
        for (Float subtrahend : subtrahends) {
            total = total - subtrahend;
        }

        Operation operation = Operation.builder()
                .type(Operation.OperationType.SUBTRACTION)
                .minuend(minuend)
                .subtrahends(subtrahends)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformDivision(Float dividend, Float divisor) {
        if (dividend == null || divisor == null) {
            throw new IllegalArgumentException("El dividendo y el divisor son obligatorios.");
        }
        if (divisor == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero.");
        }

        float total = dividend / divisor;

        Operation operation = Operation.builder()
                .type(Operation.OperationType.DIVISION)
                .dividend(dividend)
                .divisor(divisor)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformRoot(Float radicand) {
        if (radicand == null) {
            throw new IllegalArgumentException("El radicando es obligatorio.");
        }
        if (radicand < 0) {
            throw new IllegalArgumentException("No se puede calcular la raíz de un número negativo.");
        }

        float total = (float) Math.sqrt(radicand);

        Operation operation = Operation.builder()
                .type(Operation.OperationType.ROOT)
                .radicand(radicand)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformPower(Float base, Float exponent) {
        if (base == null || exponent == null) {
            throw new IllegalArgumentException("La base y el exponente son obligatorios.");
        }

        float total = (float) Math.pow(base, exponent);

        Operation operation = Operation.builder()
                .type(Operation.OperationType.POWER)
                .base(base)
                .exponent(exponent)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public List<Operation> getAllOperations() {
        return repository.findAll();
    }

    public Operation getOperation(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo.");
        }
        return repository.findById(id);
    }
}