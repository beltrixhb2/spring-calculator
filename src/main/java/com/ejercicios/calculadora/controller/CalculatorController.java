package com.ejercicios.calculadora.controller;

import com.ejercicios.calculadora.model.api.request.CalculateRequest;
import com.ejercicios.calculadora.model.api.response.CalculateResponse;
import com.ejercicios.calculadora.model.sql.Operation;
import com.ejercicios.calculadora.service.CalculatorService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1")
@Tag(name = "Calculadora", description = "Endpoints para realizar operaciones matemáticas y consultar el historial")
public class CalculatorController {

    private final CalculatorService service;

    @PostMapping("/operations")
    @io.swagger.v3.oas.annotations.Operation(
            summary = "Realizar un nuevo cálculo",
            description = "Procesa una operación matemática (suma, resta, etc.) basada en el 'type' enviado y la persiste en la base de datos."
    )
    @ApiResponse(responseCode = "200", description = "Cálculo realizado y guardado con éxito",
            content = @Content(schema = @Schema(implementation = CalculateResponse.class)))
    @ApiResponse(responseCode = "400", description = "Petición inválida (datos faltantes o error matemático como división por cero)")
    public ResponseEntity<CalculateResponse> calculate(@RequestBody CalculateRequest request) {
        log.info("Procesando operación tipo: {}", request.getType());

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
    @io.swagger.v3.oas.annotations.Operation(
            summary = "Listar historial",
            description = "Retorna todas las operaciones realizadas anteriormente almacenadas en la base de datos."
    )
    @ApiResponse(responseCode = "200", description = "Lista de operaciones obtenida correctamente")
    public ResponseEntity<List<CalculateResponse>> getAll() {
        List<CalculateResponse> responses = service.getAllOperations().stream()
                .map(this::mapToResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/operations/{id}")
    @io.swagger.v3.oas.annotations.Operation(
            summary = "Buscar operación por ID",
            description = "Obtiene los detalles de un cálculo específico mediante su identificador único."
    )
    @ApiResponse(responseCode = "200", description = "Operación encontrada")
    @ApiResponse(responseCode = "404", description = "No existe ninguna operación con ese ID")
    public ResponseEntity<CalculateResponse> getById(
            @Parameter(description = "ID numérico de la operación", example = "1")
            @PathVariable Long id) {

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