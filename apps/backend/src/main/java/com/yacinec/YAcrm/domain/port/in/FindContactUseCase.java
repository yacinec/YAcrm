package com.yacinec.YAcrm.domain.port.in;

import com.yacinec.YAcrm.domain.model.Contact;

import java.util.List;
import java.util.Optional;

public interface FindContactUseCase {
    Optional<Contact> findById(Long id);
    List<Contact> findAll();
}
