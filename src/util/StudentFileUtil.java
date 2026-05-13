package util;

import model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StudentFileUtil {

    // CSV format:
    // id,name,age,course,cgpa,skills(pipe-separated),email,placed
    public static void saveStudents(String filePath, List<Student> students) throws IOException {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists())
            parent.mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Student s : students) {
                String skills = String.join("|", s.getSkills());

                String line = s.getId() + "," +
                        safe(s.getName()) + "," +
                        s.getAge() + "," +
                        safe(s.getCourse()) + "," +
                        s.getCgpa() + "," +
                        safe(skills) + "," +
                        safe(s.getEmail()) + "," +
                        s.isPlaced();

                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static List<Student> loadStudents(String filePath) throws IOException {
        List<Student> students = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists())
            return students;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;

                String[] p = line.split(",", -1);
                if (p.length != 8)
                    continue;

                int id = Integer.parseInt(p[0]);
                String name = p[1];
                int age = Integer.parseInt(p[2]);
                String course = p[3];
                double cgpa = Double.parseDouble(p[4]);

                List<String> skills = p[5].isEmpty()
                        ? new ArrayList<>()
                        : new ArrayList<>(Arrays.asList(p[5].split("\\\\|")));

                String email = p[6];
                boolean placed = Boolean.parseBoolean(p[7]);

                Student student = new Student(id, name, age, course, cgpa, skills, email);
                student.setPlaced(placed);
                students.add(student);
            }
        }
        return students;
    }

    private static String safe(String s) {
        return s == null ? "" : s.replace(",", " ");
    }
}
