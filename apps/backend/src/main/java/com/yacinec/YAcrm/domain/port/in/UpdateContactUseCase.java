package com.yacinec.YAcrm.domain.port.in;

import com.yacinec.YAcrm.domain.model.Contact;

public interface UpdateContactUseCase {
    Contact updateContact(Long id, Contact contact);
}
