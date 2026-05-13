package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Company {
    private int id;
    private String name;
    private double minCgpa;
    private List<String> requiredSkills;
    private String role;
    private double salaryPackage;
    private String location;

    public Company() {
        this.requiredSkills = new ArrayList<>();
    }

    public Company(int id, String name, double minCgpa, List<String> requiredSkills,
            String role, double salaryPackage, String location) {
                this.id = id;
                this.name = name;
                this.minCgpa = minCgpa;
                this.requiredSkills = requiredSkills != null ? new ArrayList<>(requiredSkills) : new ArrayList<>();
                this.role = role;
                this.salaryPackage = salaryPackage;
                this.location = location;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getMinCgpa() { return minCgpa; }
    public void setMinCgpa(double minCgpa) { this.minCgpa = minCgpa; }

    public List<String> getRequiredSkills() {
        return new ArrayList<>(requiredSkills);
    }

    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills != null ? new ArrayList<>(requiredSkills) : new ArrayList<>();
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public double getSalaryPackage() { return salaryPackage; }
    public void setSalaryPackage(double salaryPackage) { this.salaryPackage = salaryPackage; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public void addRequiredSkill(String skill) {
        if (skill == null) return;
        String s = skill.trim();
        if (!s.isEmpty() && requiredSkills.stream().noneMatch(k -> k.equalsIgnoreCase(s))) {
            requiredSkills.add(s);
        }
    }

    public boolean requiresSkill(String skill) {
        if (skill == null) return false;
        String s = skill.trim();
        return requiredSkills.stream().anyMatch(k -> k.equalsIgnoreCase(s));
    }

    public boolean isEligible(Student student) {
        if (student == null) return false;
        if (student.isPlaced()) return false;
        if (student.getCgpa() < minCgpa) return false;

        for (String skill : requiredSkills) {
            if (!student.hasSkill(skill)) {
                return false;
            }
        }
        return true;
    }
    @Override
    public String toString() {
        return "Company{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", minCgpa=" + minCgpa +
                ", requiredSkills=" + requiredSkills +
                ", role='" + role + '\'' +
                ", salaryPackage=" + salaryPackage +
                ", location='" + location + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Company company = (Company) o;
        return id == company.id;
    }


    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
