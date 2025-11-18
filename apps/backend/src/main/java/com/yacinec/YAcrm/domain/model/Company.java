package com.yacinec.YAcrm.domain.model;

import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Company {

    private Long id;
    private String name;
    private String industry;
    private String website;
    private String phone;
    private String address;
    private String city;
    private String country;
    private String notes;

    @Builder.Default
    private List<Contact> contacts = new ArrayList<>();

    @Builder.Default
    private List<Deal> deals = new ArrayList<>();

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
