package com.yacinec.YAcrm.infrastructure.adapter.out.persistence;

import com.yacinec.YAcrm.domain.model.Contact;
import org.springframework.stereotype.Component;

@Component
public class ContactPersistenceMapper {

    public Contact toDomain(ContactEntity entity) {
        if (entity == null) {
            return null;
        }

        return Contact.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .jobTitle(entity.getJobTitle())
                .notes(entity.getNotes())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public ContactEntity toEntity(Contact domain) {
        if (domain == null) {
            return null;
        }

        return ContactEntity.builder()
                .id(domain.getId())
                .firstName(domain.getFirstName())
                .lastName(domain.getLastName())
                .email(domain.getEmail())
                .phone(domain.getPhone())
                .jobTitle(domain.getJobTitle())
                .companyId(domain.getCompany() != null ? domain.getCompany().getId() : null)
                .notes(domain.getNotes())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}
