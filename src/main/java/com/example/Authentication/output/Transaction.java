package com.example.Authentication.output;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {

    private Integer id;
    private Timestamp timestamp;
    private String type;
    private String actor;
    private Map<String, String> data;
}
