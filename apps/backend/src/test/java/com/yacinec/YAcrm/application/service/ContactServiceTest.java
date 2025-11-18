package com.yacinec.YAcrm.application.service;

import com.yacinec.YAcrm.domain.model.Contact;
import com.yacinec.YAcrm.domain.port.out.ContactRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactService contactService;

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = Contact.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .phone("+1234567890")
                .jobTitle("CEO")
                .build();
    }

    @Test
    void shouldCreateContact() {
        when(contactRepository.save(any(Contact.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Contact result = contactService.createContact(contact);

        assertNotNull(result);
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("john.doe@example.com", result.getEmail());
        assertNotNull(result.getCreatedAt());
        assertNotNull(result.getUpdatedAt());
        verify(contactRepository, times(1)).save(any(Contact.class));
    }

    @Test
    void shouldFindContactById() {
        when(contactRepository.findById(1L)).thenReturn(Optional.of(contact));

        Optional<Contact> result = contactService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        assertEquals("John", result.get().getFirstName());
        verify(contactRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnEmptyWhenContactNotFound() {
        when(contactRepository.findById(anyLong())).thenReturn(Optional.empty());

        Optional<Contact> result = contactService.findById(999L);

        assertFalse(result.isPresent());
        verify(contactRepository, times(1)).findById(999L);
    }

    @Test
    void shouldFindAllContacts() {
        Contact contact2 = Contact.builder()
                .id(2L)
                .firstName("Jane")
                .lastName("Smith")
                .email("jane.smith@example.com")
                .build();

        when(contactRepository.findAll()).thenReturn(Arrays.asList(contact, contact2));

        List<Contact> result = contactService.findAll();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getFirstName());
        assertEquals("Jane", result.get(1).getFirstName());
        verify(contactRepository, times(1)).findAll();
    }

    @Test
    void shouldUpdateContact() {
        when(contactRepository.existsById(1L)).thenReturn(true);
        when(contactRepository.save(any(Contact.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Contact updatedContact = Contact.builder()
                .firstName("John")
                .lastName("Updated")
                .email("john.updated@example.com")
                .build();

        Contact result = contactService.updateContact(1L, updatedContact);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertNotNull(result.getUpdatedAt());
        verify(contactRepository, times(1)).existsById(1L);
        verify(contactRepository, times(1)).save(any(Contact.class));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentContact() {
        when(contactRepository.existsById(anyLong())).thenReturn(false);

        Contact updatedContact = Contact.builder()
                .firstName("John")
                .lastName("Updated")
                .email("john.updated@example.com")
                .build();

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            contactService.updateContact(999L, updatedContact);
        });

        assertEquals("Contact not found with id: 999", exception.getMessage());
        verify(contactRepository, times(1)).existsById(999L);
        verify(contactRepository, never()).save(any(Contact.class));
    }

    @Test
    void shouldDeleteContact() {
        when(contactRepository.existsById(1L)).thenReturn(true);
        doNothing().when(contactRepository).deleteById(1L);

        contactService.deleteContact(1L);

        verify(contactRepository, times(1)).existsById(1L);
        verify(contactRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentContact() {
        when(contactRepository.existsById(anyLong())).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            contactService.deleteContact(999L);
        });

        assertEquals("Contact not found with id: 999", exception.getMessage());
        verify(contactRepository, times(1)).existsById(999L);
        verify(contactRepository, never()).deleteById(anyLong());
    }
}
