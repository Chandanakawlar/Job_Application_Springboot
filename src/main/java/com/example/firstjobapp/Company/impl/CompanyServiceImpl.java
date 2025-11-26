package com.example.firstjobapp.Company.impl;

import com.example.firstjobapp.Company.CompanyEntity;
import com.example.firstjobapp.Company.CompanyRepository;
import com.example.firstjobapp.Company.CompanyService;
import com.example.firstjobapp.job.Job;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<CompanyEntity> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public boolean updateCompany(CompanyEntity companyEntity, Long id) {
        Optional<CompanyEntity> companyOptional = companyRepository.findById(id);
        if (companyOptional.isPresent()) {
            CompanyEntity company = companyOptional.get();
            company.setDescription(companyEntity.getDescription());
            company.setName(companyEntity.getName());
            company.setJobs(companyEntity.getJobs());
            companyRepository.save(company); // Save updated company
            return true;
        }else {
            return false;
        }
    }

    @Override
    public void createCompany(CompanyEntity companyEntity) {
        companyRepository.save(companyEntity);
    }

    @Override
    public boolean deleteCompanyById(Long id) {
        if(companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            return true;
        }else {
            return false;
        }
    }

    @Override
    public CompanyEntity getCompanyById(Long id){
        return companyRepository.findById(id).orElse(null);
    }
}




















