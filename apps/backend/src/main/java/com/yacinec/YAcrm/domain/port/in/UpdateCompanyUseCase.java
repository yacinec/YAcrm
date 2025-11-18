package com.yacinec.YAcrm.domain.port.in;

import com.yacinec.YAcrm.domain.model.Company;

public interface UpdateCompanyUseCase {
    Company updateCompany(Long id, Company company);
}
