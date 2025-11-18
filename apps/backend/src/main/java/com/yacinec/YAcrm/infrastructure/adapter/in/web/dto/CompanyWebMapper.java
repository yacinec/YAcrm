package com.yacinec.YAcrm.infrastructure.adapter.in.web.dto;

import com.yacinec.YAcrm.domain.model.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyWebMapper {

    public Company toDomain(CompanyRequest request) {
        if (request == null) {
            return null;
        }

        return Company.builder()
                .name(request.getName())
                .industry(request.getIndustry())
                .website(request.getWebsite())
                .phone(request.getPhone())
                .address(request.getAddress())
                .city(request.getCity())
                .country(request.getCountry())
                .notes(request.getNotes())
                .build();
    }

    public CompanyResponse toResponse(Company domain) {
        if (domain == null) {
            return null;
        }

        return CompanyResponse.builder()
                .id(domain.getId())
                .name(domain.getName())
                .industry(domain.getIndustry())
                .website(domain.getWebsite())
                .phone(domain.getPhone())
                .address(domain.getAddress())
                .city(domain.getCity())
                .country(domain.getCountry())
                .notes(domain.getNotes())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}
