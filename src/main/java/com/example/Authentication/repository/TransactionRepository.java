package com.example.Authentication.repository;

import com.example.Authentication.entity.TransactionEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository <TransactionEntity, Integer>, JpaSpecificationExecutor<TransactionEntity> {

    List<TransactionEntity> findAll(Specification<TransactionEntity> specification);

}
