package com.example.firstjobapp.review.impl;

import com.example.firstjobapp.Company.CompanyEntity;
import com.example.firstjobapp.Company.CompanyService;
import com.example.firstjobapp.review.Review;
import com.example.firstjobapp.review.ReviewRepository;
import com.example.firstjobapp.review.ReviewService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewServiceImplement implements ReviewService {

    private ReviewRepository reviewRepository;
    private CompanyService companyService;

    public ReviewServiceImplement(ReviewRepository reviewRepository,
                                  CompanyService companyService) {
          this.reviewRepository = reviewRepository;
          this.companyService = companyService;
    }

    @Override
    public List<Review> getAllReview(Long companyId) {
        List<Review> reviews = reviewRepository.findByCompanyEntity_Id(companyId);
        return reviews;
    }

    @Override
    public boolean addReview(Long companyId, Review review) {
        CompanyEntity companyEntity = companyService.getCompanyById(companyId);
        if(companyEntity!=null){
            review.setCompanyEntity(companyEntity);
            reviewRepository.save(review);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public Review getReview(Long companyId, Long reviewId) {
        List<Review> reviews = reviewRepository.findByCompanyEntity_Id(companyId);
        return reviews.stream().filter(review->review.getId().equals(reviewId)).findFirst().orElse(null);
    }

    @Override
    public boolean updatereview(Long companyId, Long reviewId, Review updatedReview) {
        if (companyService.getCompanyById(companyId) != null){
            updatedReview.setCompanyEntity(companyService.getCompanyById(companyId));
            updatedReview.setId(reviewId);
            reviewRepository.save(updatedReview);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public boolean deleteReview(Long companyId, Long reviewId) {
        if (companyService.getCompanyById(companyId) != null
                && reviewRepository.existsById(reviewId)) {
            Review review = reviewRepository.findById(reviewId).orElse(null);
            CompanyEntity companyEntity = review.getCompanyEntity();
            companyEntity.getReviews().remove(review);
            review.setCompanyEntity(null);
            companyService.updateCompany(companyEntity, companyId);
            reviewRepository.deleteById(reviewId);
            return true;
        } else {
            return false;
        }
    }
}