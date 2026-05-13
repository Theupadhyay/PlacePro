package menu;

import model.Company;
import model.Student;
import services.CompanyService;
import services.StudentService;
import util.CompanyFileUtil;
import util.StudentFileUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppMenu {
    private final StudentService studentService;
    private final CompanyService companyService;
    private final String studentsFile;
    private final String companiesFile;
    private final Scanner sc = new Scanner(System.in);

    public AppMenu(StudentService studentService, CompanyService companyService, String studentsFile,
            String companiesFile) {
        this.studentService = studentService;
        this.companyService = companyService;
        this.studentsFile = studentsFile;
        this.companiesFile = companiesFile;
    }

    public void start() {
        while (true) {
            System.out.println("\n==== PlacePro ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Students");
            System.out.println("4. Sort Students");
            System.out.println("5. Add Company");
            System.out.println("6. View Companies");
            System.out.println("7. Show Eligible Students For Company");
            System.out.println("8. Save Data");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    viewStudents();
                    break;
                case "3":
                    searchStudents();
                    break;
                case "4":
                    sortStudents();
                    break;
                case "5":
                    addCompany();
                    break;
                case "6":
                    viewCompanies();
                    break;
                case "7":
                    showEligibleStudents();
                    break;
                case "8":
                    saveData();
                    break;
                case "0":
                    saveData();
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addStudent() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Course: ");
            String course = sc.nextLine();

            System.out.print("CGPA: ");
            double cgpa = Double.parseDouble(sc.nextLine());

            System.out.print("Skills (comma-separated): ");
            List<String> skills = parseSkills(sc.nextLine());

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Placed (true/false): ");
            boolean placed = Boolean.parseBoolean(sc.nextLine());

            Student student = new Student(id, name, age, course, cgpa, skills, email);
            student.setPlaced(placed);
            studentService.addStudent(student);
            System.out.println("Student added.");
        } catch (Exception e) {
            System.out.println("Invalid input. Student not added.");
        }
    }

    private void viewStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void searchStudents() {
        System.out.println("Search by: 1) Name 2) Course 3) Skill");
        System.out.print("Choose: ");
        String choice = sc.nextLine().trim();

        List<Student> result = new ArrayList<>();
        switch (choice) {
            case "1":
                System.out.print("Enter name keyword: ");
                result = studentService.searchByName(sc.nextLine());
                break;
            case "2":
                System.out.print("Enter course: ");
                result = studentService.searchByCourse(sc.nextLine());
                break;
            case "3":
                System.out.print("Enter skill: ");
                result = studentService.searchBySkill(sc.nextLine());
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        if (result.isEmpty()) {
            System.out.println("No matching students.");
        } else {
            result.forEach(System.out::println);
        }
    }

    private void sortStudents() {
        System.out.println("Sort by: 1) CGPA(desc) 2) Name 3) ID");
        System.out.print("Choose: ");
        String choice = sc.nextLine().trim();

        switch (choice) {
            case "1":
                studentService.sortByCgpa();
                break;
            case "2":
                studentService.sortByName();
                break;
            case "3":
                studentService.sortById();
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        System.out.println("Students sorted.");
    }

    private void addCompany() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Min CGPA: ");
            double minCgpa = Double.parseDouble(sc.nextLine());

            System.out.print("Required skills (comma-separated): ");
            List<String> requiredSkills = parseSkills(sc.nextLine());

            System.out.print("Role: ");
            String role = sc.nextLine();

            System.out.print("Salary package: ");
            double salaryPackage = Double.parseDouble(sc.nextLine());

            System.out.print("Location: ");
            String location = sc.nextLine();

            Company company = new Company(id, name, minCgpa, requiredSkills, role, salaryPackage, location);
            companyService.addCompany(company);
            System.out.println("Company added.");
        } catch (Exception e) {
            System.out.println("Invalid input. Company not added.");
        }
    }

    private void viewCompanies() {
        List<Company> companies = companyService.getAllCompanies();
        if (companies.isEmpty()) {
            System.out.println("No companies found.");
            return;
        }
        for (Company company : companies) {
            System.out.println(company);
        }
    }

    private void showEligibleStudents() {
        try {
            System.out.print("Enter company ID: ");
            int companyId = Integer.parseInt(sc.nextLine());

            Company company = companyService.findCompanyById(companyId);
            if (company == null) {
                System.out.println("Company not found.");
                return;
            }

            List<Student> eligible = companyService.getEligibleStudentsForCompany(company,
                    studentService.getAllStudents());

            if (eligible.isEmpty()) {
                System.out.println("No eligible students.");
                return;
            }

            System.out.println("Eligible students for " + company.getName() + ":");
            for (Student student : eligible) {
                System.out.println(student);
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    private void saveData() {
        try {
            StudentFileUtil.saveStudents(studentsFile, studentService.getAllStudents());
            CompanyFileUtil.saveCompanies(companiesFile, companyService.getAllCompanies());
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private List<String> parseSkills(String input) {
        List<String> list = new ArrayList<>();
        if (input == null || input.trim().isEmpty())
            return list;

        String[] parts = input.split(",");
        for (String part : parts) {
            String skill = part.trim();
            if (!skill.isEmpty())
                list.add(skill);
        }
        return list;
    }
}
