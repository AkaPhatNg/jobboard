package com.t2404e.jobboard.repository;

import com.t2404e.jobboard.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompanyRepository extends JpaRepository<Company, Long>{
    List<Company> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
    List<Company> findByDeleteStatus(Company.DeleteStatus status);
}
