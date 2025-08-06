package com.example.Authentication.controller;

import com.example.Authentication.output.Transaction;
import com.example.Authentication.service.ISearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
public class SearchController {

    private final ISearchService service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Transaction> searchTransactions(@RequestParam Map<String, String> searchInput) {
        return service.searchTransaction(searchInput);
    }
}
