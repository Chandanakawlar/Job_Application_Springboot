package com.example.firstjobapp.Company;

import com.example.firstjobapp.job.Job;
import jakarta.persistence.OneToMany;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/companies")
public class CompanyController {

    private CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<List<CompanyEntity>> getAllCompanies(){
        return new ResponseEntity<>(companyService.getAllCompanies(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompanies(@PathVariable Long id,
                                                  @RequestBody CompanyEntity companyEntity){
        companyService.updateCompany(companyEntity, id);
        return new ResponseEntity<>("Company updated successfully", HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> addCompany(@RequestBody CompanyEntity companyEntity){
        companyService.createCompany(companyEntity);
        return new ResponseEntity<>("Company added successfully", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id) {
        boolean isDelete = companyService.deleteCompanyById(id);
        if (isDelete) {
            return new ResponseEntity<>("Company deleted Successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Company not Found", HttpStatus.OK);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyEntity> getCompany(@PathVariable Long id){
        CompanyEntity companyEntity=companyService.getCompanyById(id);
        if(companyEntity!=null){
            return new ResponseEntity<>(companyEntity, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}








