package util;

import model.Company;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CompanyFileUtil {

    // CSV format:
    // id,name,minCgpa,requiredSkills(pipe-separated),role,salaryPackage,location
    public static void saveCompanies(String filePath, List<Company> companies) throws IOException {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists())
            parent.mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Company c : companies) {
                String skills = String.join("|", c.getRequiredSkills());

                String line = c.getId() + "," +
                        safe(c.getName()) + "," +
                        c.getMinCgpa() + "," +
                        safe(skills) + "," +
                        safe(c.getRole()) + "," +
                        c.getSalaryPackage() + "," +
                        safe(c.getLocation());

                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static List<Company> loadCompanies(String filePath) throws IOException {
        List<Company> companies = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists())
            return companies;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;

                String[] p = line.split(",", -1);
                if (p.length != 7)
                    continue;

                int id = Integer.parseInt(p[0]);
                String name = p[1];
                double minCgpa = Double.parseDouble(p[2]);

                List<String> requiredSkills = p[3].isEmpty()
                        ? new ArrayList<>()
                        : new ArrayList<>(Arrays.asList(p[3].split("\\\\|")));

                String role = p[4];
                double salaryPackage = Double.parseDouble(p[5]);
                String location = p[6];

                companies.add(new Company(id, name, minCgpa, requiredSkills, role, salaryPackage, location));
            }
        }
        return companies;
    }

    private static String safe(String s) {
        return s == null ? "" : s.replace(",", " ");
    }
}
