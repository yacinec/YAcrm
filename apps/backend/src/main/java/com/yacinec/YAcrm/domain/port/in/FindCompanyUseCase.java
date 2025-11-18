package com.yacinec.YAcrm.domain.port.in;

import com.yacinec.YAcrm.domain.model.Company;

import java.util.List;
import java.util.Optional;

public interface FindCompanyUseCase {
    Optional<Company> findById(Long id);
    List<Company> findAll();
}
