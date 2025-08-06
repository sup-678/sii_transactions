package com.example.Authentication.service;


import com.example.Authentication.entity.TransactionEntity;
import com.example.Authentication.exception.TransactionNotFound;
import com.example.Authentication.input.TransactionInput;
import com.example.Authentication.mapper.TransactionMapper;
import com.example.Authentication.output.Transaction;
import com.example.Authentication.repository.TransactionRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionService implements ITransactionService{

    private final TransactionRepository transactionRepository;
    private final TransactionMapper mapper;

    @Override
    public Transaction createTransaction(TransactionInput input) {
        TransactionEntity tEntity = new TransactionEntity();
        if (!input.getActor().equalsIgnoreCase(tEntity.getActor())) {
            tEntity.setType(input.getType());
            tEntity.setActor(input.getActor());
            tEntity.setTimestamp(input.getTimestamp());
            tEntity.setData(input.getTransactionData());
            tEntity = transactionRepository.save(tEntity);
            return mapper.mapToModel(tEntity);
        } else {
            throw new TransactionNotFound("This Actor already exist : " + input.getActor());
        }
    }

    @Override
    public Transaction getById(Integer id) {
        return transactionRepository.findById(id)
                .map(mapper::mapToModel)
                .orElseThrow(() -> new TransactionNotFound("Entity for given id : " + id + " doesn't exist"));
    }

    @Override
    public Transaction updateTransaction(Integer id, TransactionInput input) {
        return transactionRepository.findById(id)
                .map(entity -> {
                    entity.setId(id);
                    entity.setTimestamp(input.getTimestamp());
                    entity.setType(input.getType());
                    entity.setActor(input.getActor());
                    transactionRepository.save(entity);
                    return mapper.mapToModel(entity);
                }).orElseThrow(() -> new TransactionNotFound("Entity for given id : " + id + " doesn't exist for update"));
    }

    @Override
    public void deleteTransaction(Integer id) {
        boolean isIdExist = transactionRepository.existsById(id);
        if (!isIdExist) {
            throw new TransactionNotFound("Transaction with Id " + id + " does not exist for deletion");
        } else {
            transactionRepository.deleteById(id);
        }
    }

}
