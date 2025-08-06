package com.example.Authentication.repository;

import com.example.Authentication.entity.TransactionEntity;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class TransactionSpecification {

    private static final List<DateTimeFormatter> formatters = List.of(
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
    );

    public static Specification<TransactionEntity> search(Map<String, String> searchInput) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            for (Map.Entry<String, String> entry : searchInput.entrySet()) {
                if (StringUtils.isNotBlank(entry.getKey())) {
                    switch (entry.getKey()) {
                        case "actor" ->
                                predicates.add(criteriaBuilder.like(root.get("actor"), likePattern(entry.getValue().trim())));
                        case "type" ->
                                predicates.add(criteriaBuilder.like(root.get("type"), likePattern(entry.getValue().trim())));
                        case "from" -> {
                            LocalDateTime start = parseToTimestamp(entry.getValue().trim());
                            predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("timestamp"), start));
                        }
                        case "upto" -> {
                            LocalDateTime end = parseToTimestamp(entry.getValue().trim());
                            predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("timestamp"), end));
                        }
                        default -> {
                            Expression<String> expr = criteriaBuilder.function(
                                    "JSON_EXTRACT", String.class,
                                    root.get("data"),
                                    criteriaBuilder.literal("$." + entry.getKey().trim())
                            );
                            predicates.add(criteriaBuilder.equal(expr, entry.getValue().trim()));

                        }
                    }
                }
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static String likePattern(String value) {
        return "%" + value + "%";
    }

    private static LocalDateTime parseToTimestamp(String dateStr) {

        if (StringUtils.isNotBlank(dateStr)) {
            for (DateTimeFormatter formatter : formatters) {
                try {
                    return LocalDateTime.parse(dateStr, formatter);
                } catch (DateTimeParseException ignored) {

                }
            }
        }
        return null;
    }
}
