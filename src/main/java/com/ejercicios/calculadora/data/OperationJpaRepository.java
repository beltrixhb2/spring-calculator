package com.ejercicios.calculadora.data;

import com.ejercicios.calculadora.model.sql.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationJpaRepository extends JpaRepository<Operation, Long> {
}
