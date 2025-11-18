package com.yacinec.YAcrm.infrastructure.adapter.in.web.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String jobTitle;
    private Long companyId;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
