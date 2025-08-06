package com.example.Authentication.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransactionInput {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    private Date timestamp;
    @NotBlank(message = "Please provide a type")
    private String type;
    @NotBlank(message = "Please provide a actor")
    private String actor;
    @NotEmpty
    private Map<String, String> transactionData;
}
