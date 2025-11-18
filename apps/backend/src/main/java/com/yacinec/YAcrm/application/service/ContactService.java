package com.yacinec.YAcrm.application.service;

import com.yacinec.YAcrm.domain.model.Contact;
import com.yacinec.YAcrm.domain.port.in.CreateContactUseCase;
import com.yacinec.YAcrm.domain.port.in.DeleteContactUseCase;
import com.yacinec.YAcrm.domain.port.in.FindContactUseCase;
import com.yacinec.YAcrm.domain.port.in.UpdateContactUseCase;
import com.yacinec.YAcrm.domain.port.out.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactService implements CreateContactUseCase, FindContactUseCase, UpdateContactUseCase, DeleteContactUseCase {

    private final ContactRepository contactRepository;

    @Override
    public Contact createContact(Contact contact) {
        contact.setCreatedAt(LocalDateTime.now());
        contact.setUpdatedAt(LocalDateTime.now());
        return contactRepository.save(contact);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Contact> findById(Long id) {
        return contactRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    @Override
    public Contact updateContact(Long id, Contact contact) {
        if (!contactRepository.existsById(id)) {
            throw new RuntimeException("Contact not found with id: " + id);
        }
        contact.setId(id);
        contact.setUpdatedAt(LocalDateTime.now());
        return contactRepository.save(contact);
    }

    @Override
    public void deleteContact(Long id) {
        if (!contactRepository.existsById(id)) {
            throw new RuntimeException("Contact not found with id: " + id);
        }
        contactRepository.deleteById(id);
    }
}
