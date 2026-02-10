package com.ejercicios.calculadora.controller;

import com.ejercicios.calculadora.model.api.request.CalculateRequest;
import com.ejercicios.calculadora.model.api.response.CalculateResponse;
import com.ejercicios.calculadora.model.sql.Operation;
import com.ejercicios.calculadora.service.CalculatorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1")
public class CalculatorController {

    private final CalculatorService service;

    @PostMapping("/operations")
    public ResponseEntity<CalculateResponse> calculate(@RequestBody CalculateRequest request) {

        Operation resultEntity;

        switch (request.getType()) {
            case "ADDITION":
                resultEntity = service.PerformAddition(request.getOperands());
                break;
            case "MULTIPLICATION":
                resultEntity = service.PerformMultiplication(request.getOperands());
                break;
            case "SUBTRACTION":
                resultEntity = service.PerformSubtraction(request.getMinuend(), request.getSubtrahends());
                break;
            case "DIVISION":
                resultEntity = service.PerformDivision(request.getDividend(), request.getDivisor());
                break;
            case "ROOT":
                resultEntity = service.PerformRoot(request.getRadicand());
                break;
            case "POWER":
                resultEntity = service.PerformPower(request.getBase(), request.getExponent());
                break;
            default:
                return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(mapToResponse(resultEntity));
    }

    @GetMapping("/operations")
    public ResponseEntity<List<CalculateResponse>> getAll() {
        List<Operation> entities = service.getAllOperations();
        List<CalculateResponse> responses = entities.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/operations/{id}")
    public ResponseEntity<CalculateResponse> getById(@PathVariable Long id) {
        Operation entity = service.getOperation(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mapToResponse(entity));
    }

    private CalculateResponse mapToResponse(Operation entity) {
        return CalculateResponse.builder()
                .id(entity.getId())
                .type(entity.getType().name())
                .result(entity.getResult())
                .operands(entity.getOperands())
                .minuend(entity.getMinuend())
                .subtrahends(entity.getSubtrahends())
                .dividend(entity.getDividend())
                .divisor(entity.getDivisor())
                .radicand(entity.getRadicand())
                .base(entity.getBase())
                .exponent(entity.getExponent())
                .build();
    }
}