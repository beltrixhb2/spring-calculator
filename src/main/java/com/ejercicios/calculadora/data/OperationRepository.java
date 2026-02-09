package com.ejercicios.calculadora.data;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import com.ejercicios.calculadora.model.sql.Operation;

import java.util.List;

@Repository
@RequiredArgsConstructor
@Slf4j
public class OperationRepository {

    private final OperationJpaRepository repository;

    public Operation save(Operation operation){
        return repository.save(operation);
    }

    public List<Operation> findAll(){
        return repository.findAll();
    }

    public Operation findById(Long id){
        return repository.findById(id).orElse(null);
    }

}
