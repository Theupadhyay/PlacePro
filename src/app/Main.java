package app;

import menu.AppMenu;
import services.CompanyService;
import services.StudentService;
import util.CompanyFileUtil;
import util.StudentFileUtil;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        CompanyService companyService = new CompanyService();

        String studentsFile = "src/data/students.csv";
        String companiesFile = "src/data/companies.csv";

        try {
            studentService.getAllStudents().addAll(StudentFileUtil.loadStudents(studentsFile));
            companyService.getAllCompanies().addAll(CompanyFileUtil.loadCompanies(companiesFile));
        } catch (IOException e) {
            System.out.println("Warning while loading data: " + e.getMessage());
        }

        AppMenu appMenu = new AppMenu(studentService, companyService, studentsFile, companiesFile);
        appMenu.start();
    }
}
