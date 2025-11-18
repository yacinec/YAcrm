package com.yacinec.YAcrm.domain.port.in;

import com.yacinec.YAcrm.domain.model.Company;

public interface CreateCompanyUseCase {
    Company createCompany(Company company);
}
