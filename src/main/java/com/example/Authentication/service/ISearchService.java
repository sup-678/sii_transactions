package com.example.Authentication.service;

import com.example.Authentication.output.Transaction;

import java.util.List;
import java.util.Map;

public interface ISearchService {
    List<Transaction> searchTransaction(Map<String, String> searchInput);
}
