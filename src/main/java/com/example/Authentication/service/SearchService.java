package com.example.Authentication.service;

import com.example.Authentication.entity.TransactionEntity;
import com.example.Authentication.mapper.TransactionMapper;
import com.example.Authentication.output.Transaction;
import com.example.Authentication.repository.TransactionRepository;
import com.example.Authentication.repository.TransactionSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SearchService implements ISearchService{

    private final TransactionRepository repository;
    private final TransactionMapper mapper;

    @Override
    public List<Transaction> searchTransaction(Map<String, String> searchInput) {
        Specification<TransactionEntity> specification = TransactionSpecification.search(searchInput);
        List<TransactionEntity> transactions = repository.findAll(specification);
        return mapper.mapEntity(transactions);
    }


}
