package com.example.firstjobapp.Company;

import java.util.List;

public interface CompanyService {
    List<CompanyEntity> getAllCompanies();
    boolean updateCompany(CompanyEntity companyEntity, Long id);
    void createCompany(CompanyEntity companyEntity);
    boolean deleteCompanyById(Long id);
    CompanyEntity getCompanyById(Long id);
}
