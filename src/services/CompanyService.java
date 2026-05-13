package services;

import model.Company;
import model.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CompanyService {
    private final List<Company> companies = new ArrayList<>();

    public void addCompany(Company company) {
        companies.add(company);
    }

    public List<Company> getAllCompanies() {
        return companies;
    }

    public Company findCompanyById(int id) {
        for (Company company : companies) {
            if (company.getId() == id) return company;
        }
        return null;
    }

    public boolean updateCompany(int id, Company updatedCompany) {
        Company existing = findCompanyById(id);
        if (existing == null) return false;

        existing.setName(updatedCompany.getName());
        existing.setMinCgpa(updatedCompany.getMinCgpa());
        existing.setRequiredSkills(updatedCompany.getRequiredSkills());
        existing.setRole(updatedCompany.getRole());
        existing.setSalaryPackage(updatedCompany.getSalaryPackage());
        existing.setLocation(updatedCompany.getLocation());

        return true;
    }

    public boolean deleteCompany(int id) {
        Company company = findCompanyById(id);
        if (company == null) return false;
        companies.remove(company);
        return true;
    }

    public List<Company> searchByName(String name) {
        List<Company> result = new ArrayList<>();
        for (Company company : companies) {
            if (company.getName() != null &&
                company.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(company);
            }
        }
        return result;
    }

    public List<Company> searchByRole(String role) {
        List<Company> result = new ArrayList<>();
        for (Company company : companies) {
            if (company.getRole() != null &&
                company.getRole().equalsIgnoreCase(role)) {
                result.add(company);
            }
        }
        return result;
    }

    public void sortByPackageDesc() {
        companies.sort(Comparator.comparingDouble(Company::getSalaryPackage).reversed());
    }

    public void sortByName() {
        companies.sort(Comparator.comparing(Company::getName, String.CASE_INSENSITIVE_ORDER));
    }

    public List<Student> getEligibleStudentsForCompany(Company company, List<Student> students) {
        List<Student> eligible = new ArrayList<>();
        if (company == null || students == null) return eligible;

        for (Student student : students) {
            if (company.isEligible(student)) {
                eligible.add(student);
            }
        }
        return eligible;
    }
}