package com.yacinec.YAcrm.infrastructure.adapter.in.web.dto;

import com.yacinec.YAcrm.domain.model.Company;
import com.yacinec.YAcrm.domain.model.Contact;
import org.springframework.stereotype.Component;

@Component
public class ContactWebMapper {

    public Contact toDomain(ContactRequest request) {
        if (request == null) {
            return null;
        }

        Contact contact = Contact.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .jobTitle(request.getJobTitle())
                .notes(request.getNotes())
                .build();

        if (request.getCompanyId() != null) {
            Company company = Company.builder()
                    .id(request.getCompanyId())
                    .build();
            contact.setCompany(company);
        }

        return contact;
    }

    public ContactResponse toResponse(Contact domain) {
        if (domain == null) {
            return null;
        }

        return ContactResponse.builder()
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
