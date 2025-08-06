package com.example.Authentication.mapper;

import com.example.Authentication.entity.TransactionEntity;
import com.example.Authentication.output.Transaction;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    Transaction mapToModel(TransactionEntity entity);

    List<Transaction> mapEntity(List<TransactionEntity> entities) ;
}
