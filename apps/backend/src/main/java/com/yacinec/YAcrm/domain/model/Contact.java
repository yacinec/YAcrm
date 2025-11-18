package com.yacinec.YAcrm.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Contact {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String jobTitle;
    private Company company;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
