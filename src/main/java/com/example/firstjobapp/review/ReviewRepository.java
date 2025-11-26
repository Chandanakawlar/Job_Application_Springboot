package com.example.firstjobapp.review;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByCompanyEntity_Id(Long companyId);
}
