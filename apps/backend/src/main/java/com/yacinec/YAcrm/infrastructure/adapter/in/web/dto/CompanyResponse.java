package com.yacinec.YAcrm.infrastructure.adapter.in.web.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyResponse {

    private Long id;
    private String name;
    private String industry;
    private String website;
    private String phone;
    private String address;
    private String city;
    private String country;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
