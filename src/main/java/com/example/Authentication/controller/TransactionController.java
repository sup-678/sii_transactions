package com.example.Authentication.controller;

import com.example.Authentication.input.TransactionInput;
import com.example.Authentication.output.Transaction;
import com.example.Authentication.service.ITransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final ITransactionService service;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public Transaction createTransaction( @RequestBody @Valid TransactionInput input) {
        return service.createTransaction(input);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Transaction getTransaction(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Transaction updateTransaction(@PathVariable Integer id, @RequestBody @Valid TransactionInput input) {
        return service.updateTransaction(id, input);
    }

    @DeleteMapping(value = "/{id}")
    public void deleteTransaction(@PathVariable Integer id) {
        service.deleteTransaction(id);
    }

}
