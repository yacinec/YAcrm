package com.yacinec.YAcrm.application.service;

import com.yacinec.YAcrm.domain.model.Company;
import com.yacinec.YAcrm.domain.port.out.CompanyRepository;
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
class CompanyServiceTest {

    @Mock
    private CompanyRepository companyRepository;

    @InjectMocks
    private CompanyService companyService;

    private Company company;

    @BeforeEach
    void setUp() {
        company = Company.builder()
                .id(1L)
                .name("Acme Corp")
                .industry("Technology")
                .website("https://acme.com")
                .phone("+1234567890")
                .address("123 Main St")
                .city("New York")
                .country("USA")
                .build();
    }

    @Test
    void shouldCreateCompany() {
        when(companyRepository.save(any(Company.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Company result = companyService.createCompany(company);

        assertNotNull(result);
        assertEquals("Acme Corp", result.getName());
        assertEquals("Technology", result.getIndustry());
        assertNotNull(result.getCreatedAt());
        assertNotNull(result.getUpdatedAt());
        verify(companyRepository, times(1)).save(any(Company.class));
    }

    @Test
    void shouldFindCompanyById() {
        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));

        Optional<Company> result = companyService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        assertEquals("Acme Corp", result.get().getName());
        verify(companyRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnEmptyWhenCompanyNotFound() {
        when(companyRepository.findById(anyLong())).thenReturn(Optional.empty());

        Optional<Company> result = companyService.findById(999L);

        assertFalse(result.isPresent());
        verify(companyRepository, times(1)).findById(999L);
    }

    @Test
    void shouldFindAllCompanies() {
        Company company2 = Company.builder()
                .id(2L)
                .name("Tech Solutions")
                .industry("Software")
                .build();

        when(companyRepository.findAll()).thenReturn(Arrays.asList(company, company2));

        List<Company> result = companyService.findAll();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Acme Corp", result.get(0).getName());
        assertEquals("Tech Solutions", result.get(1).getName());
        verify(companyRepository, times(1)).findAll();
    }

    @Test
    void shouldUpdateCompany() {
        when(companyRepository.existsById(1L)).thenReturn(true);
        when(companyRepository.save(any(Company.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Company updatedCompany = Company.builder()
                .name("Acme Corp Updated")
                .industry("Tech")
                .build();

        Company result = companyService.updateCompany(1L, updatedCompany);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertNotNull(result.getUpdatedAt());
        verify(companyRepository, times(1)).existsById(1L);
        verify(companyRepository, times(1)).save(any(Company.class));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentCompany() {
        when(companyRepository.existsById(anyLong())).thenReturn(false);

        Company updatedCompany = Company.builder()
                .name("Updated Company")
                .build();

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            companyService.updateCompany(999L, updatedCompany);
        });

        assertEquals("Company not found with id: 999", exception.getMessage());
        verify(companyRepository, times(1)).existsById(999L);
        verify(companyRepository, never()).save(any(Company.class));
    }

    @Test
    void shouldDeleteCompany() {
        when(companyRepository.existsById(1L)).thenReturn(true);
        doNothing().when(companyRepository).deleteById(1L);

        companyService.deleteCompany(1L);

        verify(companyRepository, times(1)).existsById(1L);
        verify(companyRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentCompany() {
        when(companyRepository.existsById(anyLong())).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            companyService.deleteCompany(999L);
        });

        assertEquals("Company not found with id: 999", exception.getMessage());
        verify(companyRepository, times(1)).existsById(999L);
        verify(companyRepository, never()).deleteById(anyLong());
    }
}
