package com.t2404e.jobboard.controller;

import com.t2404e.jobboard.model.Company;
import com.t2404e.jobboard.repository.CompanyRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CompanyController {
    private final CompanyRepository companyRepository;
    public CompanyController(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }
    @GetMapping("/companies")
    public String ListCompanies(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Company> data = (q == null || q.isBlank())
                ? companyRepository.findByDeleteStatus(Company.DeleteStatus.Active)
                : companyRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(q,q);
        model.addAttribute("companies", data);
        model.addAttribute("q", q);
        return "companies";
    }
@GetMapping("/companies/{id}")
    public Company findById(long id) {
        return companyRepository.findById(id).get();
    }
    @GetMapping("/companies/add")
    public String showCompanyForm(Model model) {
        model.addAttribute("company", new Company());
        return "company-form";
    }
    @PostMapping("/companies")
    public String save(@Valid Company company, BindingResult  result) {
        if (result.hasErrors()) {
            company.setName(company.getName());
            company.setEmail(company.getEmail());
            company.setAddress(company.getAddress());
            company.setWebsite(company.getWebsite());
            return "company-form";
        }
        companyRepository.save(company);
        return "redirect:/companies";
    }
    @GetMapping("/companies/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid company Id:" + id));
        model.addAttribute("company", company);
        return "company-form";
    }
    @PutMapping("/companies/{id}")
    public String update(@PathVariable("id") Long id, @Valid Company company, BindingResult result) {
        if (result.hasErrors()) {
            company.setId(id);
            return "company-form";
        }
        companyRepository.save(company);
        return "redirect:/companies";
    }
    @GetMapping("/companies/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid company Id:" + id));
        company.setDeleteStatus(Company.DeleteStatus.Deleted);
        companyRepository.save(company);
        return "redirect:/companies";
    }
}
