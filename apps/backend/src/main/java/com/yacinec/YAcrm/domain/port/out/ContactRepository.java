package com.yacinec.YAcrm.domain.port.out;

import com.yacinec.YAcrm.domain.model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {
    Contact save(Contact contact);
    Optional<Contact> findById(Long id);
    List<Contact> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
