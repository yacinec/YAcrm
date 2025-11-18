package com.yacinec.YAcrm.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Deal {

    private Long id;
    private String name;
    private BigDecimal amount;

    @Builder.Default
    private DealStatus status = DealStatus.NEW;

    private LocalDate expectedCloseDate;
    private LocalDate closeDate;
    private Company company;
    private Contact contact;
    private String notes;

    @Builder.Default
    private Integer position = 0;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
