package com.yacinec.YAcrm.application.service;

import com.yacinec.YAcrm.domain.model.Company;
import com.yacinec.YAcrm.domain.port.in.CreateCompanyUseCase;
import com.yacinec.YAcrm.domain.port.in.DeleteCompanyUseCase;
import com.yacinec.YAcrm.domain.port.in.FindCompanyUseCase;
import com.yacinec.YAcrm.domain.port.in.UpdateCompanyUseCase;
import com.yacinec.YAcrm.domain.port.out.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CompanyService implements CreateCompanyUseCase, FindCompanyUseCase, UpdateCompanyUseCase, DeleteCompanyUseCase {

    private final CompanyRepository companyRepository;

    @Override
    public Company createCompany(Company company) {
        company.setCreatedAt(LocalDateTime.now());
        company.setUpdatedAt(LocalDateTime.now());
        return companyRepository.save(company);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Company> findById(Long id) {
        return companyRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Company> findAll() {
        return companyRepository.findAll();
    }

    @Override
    public Company updateCompany(Long id, Company company) {
        if (!companyRepository.existsById(id)) {
            throw new RuntimeException("Company not found with id: " + id);
        }
        company.setId(id);
        company.setUpdatedAt(LocalDateTime.now());
        return companyRepository.save(company);
    }

    @Override
    public void deleteCompany(Long id) {
        if (!companyRepository.existsById(id)) {
            throw new RuntimeException("Company not found with id: " + id);
        }
        companyRepository.deleteById(id);
    }
}
