package com.yacinec.YAcrm.infrastructure.adapter.in.web;

import com.yacinec.YAcrm.domain.model.Contact;
import com.yacinec.YAcrm.domain.port.in.CreateContactUseCase;
import com.yacinec.YAcrm.domain.port.in.DeleteContactUseCase;
import com.yacinec.YAcrm.domain.port.in.FindContactUseCase;
import com.yacinec.YAcrm.domain.port.in.UpdateContactUseCase;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.ContactWebMapper;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.ContactRequest;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.ContactResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final CreateContactUseCase createContactUseCase;
    private final FindContactUseCase findContactUseCase;
    private final UpdateContactUseCase updateContactUseCase;
    private final DeleteContactUseCase deleteContactUseCase;
    private final ContactWebMapper mapper;

    @PostMapping
    public ResponseEntity<ContactResponse> createContact(@Valid @RequestBody ContactRequest request) {
        Contact contact = mapper.toDomain(request);
        Contact createdContact = createContactUseCase.createContact(contact);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(createdContact));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactResponse> getContactById(@PathVariable Long id) {
        return findContactUseCase.findById(id)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<ContactResponse>> getAllContacts() {
        List<ContactResponse> contacts = findContactUseCase.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(contacts);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactResponse> updateContact(
            @PathVariable Long id,
            @Valid @RequestBody ContactRequest request) {
        Contact contact = mapper.toDomain(request);
        Contact updatedContact = updateContactUseCase.updateContact(id, contact);
        return ResponseEntity.ok(mapper.toResponse(updatedContact));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        deleteContactUseCase.deleteContact(id);
        return ResponseEntity.noContent().build();
    }
}
