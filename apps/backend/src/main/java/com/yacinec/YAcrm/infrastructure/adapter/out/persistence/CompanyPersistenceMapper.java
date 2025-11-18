package com.yacinec.YAcrm.infrastructure.adapter.out.persistence;

import com.yacinec.YAcrm.domain.model.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyPersistenceMapper {

    public Company toDomain(CompanyEntity entity) {
        if (entity == null) {
            return null;
        }

        return Company.builder()
                .id(entity.getId())
                .name(entity.getName())
                .industry(entity.getIndustry())
                .website(entity.getWebsite())
                .phone(entity.getPhone())
                .address(entity.getAddress())
                .city(entity.getCity())
                .country(entity.getCountry())
                .notes(entity.getNotes())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public CompanyEntity toEntity(Company domain) {
        if (domain == null) {
            return null;
        }

        return CompanyEntity.builder()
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
