package com.yacinec.YAcrm.domain.port.in;

import com.yacinec.YAcrm.domain.model.Contact;

public interface CreateContactUseCase {
    Contact createContact(Contact contact);
}
