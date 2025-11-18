package com.yacinec.YAcrm.infrastructure.adapter.in.web;

import com.yacinec.YAcrm.domain.model.Company;
import com.yacinec.YAcrm.domain.port.in.CreateCompanyUseCase;
import com.yacinec.YAcrm.domain.port.in.DeleteCompanyUseCase;
import com.yacinec.YAcrm.domain.port.in.FindCompanyUseCase;
import com.yacinec.YAcrm.domain.port.in.UpdateCompanyUseCase;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.CompanyRequest;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.CompanyResponse;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.CompanyWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CreateCompanyUseCase createCompanyUseCase;
    private final FindCompanyUseCase findCompanyUseCase;
    private final UpdateCompanyUseCase updateCompanyUseCase;
    private final DeleteCompanyUseCase deleteCompanyUseCase;
    private final CompanyWebMapper mapper;

    @PostMapping
    public ResponseEntity<CompanyResponse> createCompany(@Valid @RequestBody CompanyRequest request) {
        Company company = mapper.toDomain(request);
        Company createdCompany = createCompanyUseCase.createCompany(company);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(createdCompany));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getCompanyById(@PathVariable Long id) {
        return findCompanyUseCase.findById(id)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<CompanyResponse>> getAllCompanies() {
        List<CompanyResponse> companies = findCompanyUseCase.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(companies);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> updateCompany(
            @PathVariable Long id,
            @Valid @RequestBody CompanyRequest request) {
        Company company = mapper.toDomain(request);
        Company updatedCompany = updateCompanyUseCase.updateCompany(id, company);
        return ResponseEntity.ok(mapper.toResponse(updatedCompany));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        deleteCompanyUseCase.deleteCompany(id);
        return ResponseEntity.noContent().build();
    }
}
