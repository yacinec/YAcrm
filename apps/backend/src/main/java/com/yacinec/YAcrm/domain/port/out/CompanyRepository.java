package com.yacinec.YAcrm.domain.port.out;

import com.yacinec.YAcrm.domain.model.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository {
    Company save(Company company);
    Optional<Company> findById(Long id);
    List<Company> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
