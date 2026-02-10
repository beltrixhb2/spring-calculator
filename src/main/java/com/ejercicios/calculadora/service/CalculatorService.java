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

    public Operation PerformAddition(List<Float> operands){
        float total = 0;
        for (Float operand: operands){
            total = total + operand;
        }

        Operation operation = Operation.builder()
                .type(Operation.OperationType.ADDITION)
                .operands(operands)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformMultiplication(List<Float> operands){
        float total = 1;
        for (Float operand: operands){
            total = total * operand;
        }

        Operation operation = Operation.builder()
                .type(Operation.OperationType.MULTIPLICATION)
                .operands(operands)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformSubtraction(Float minuend, List<Float> subtrahends){
        float total = minuend;
        for (Float subtrahend: subtrahends){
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
        if (divisor == 0){
            throw new IllegalArgumentException("No se puede dividir por cero");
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
        float total = (float) Math.sqrt(radicand);

        Operation operation = Operation.builder()
                .type(Operation.OperationType.ROOT)
                .radicand(radicand)
                .result(total)
                .build();

        return repository.save(operation);
    }

    public Operation PerformPower(Float base, Float exponent) {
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

    public Operation getOperation(Long id){
        return repository.findById(id);
    }




}
