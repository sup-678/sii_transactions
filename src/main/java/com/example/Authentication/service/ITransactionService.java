package com.example.Authentication.service;

import com.example.Authentication.input.TransactionInput;
import com.example.Authentication.output.Transaction;

public interface ITransactionService {

    Transaction createTransaction(TransactionInput input);
    Transaction getById(Integer id);
    Transaction updateTransaction(Integer id, TransactionInput input);
    void deleteTransaction(Integer id);
}
