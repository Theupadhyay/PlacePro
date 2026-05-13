package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

public class Student {
    private int id;
    private String name;
    private int age;
    private String course;
    private double cgpa;
    private List<String> skills;
    private String email;
    private boolean placed;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public Student() {
        this.skills = new ArrayList<>();
    }

    public Student(int id, String name, int age, String course, double cgpa, List<String> skills, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.cgpa = cgpa;
        this.skills = skills != null ? new ArrayList<>(skills) : new ArrayList<>();
        this.email = email;
        this.placed = false;
    }

    // Getters / Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public List<String> getSkills() {
        return new ArrayList<>(skills);
    }

    public void setSkills(List<String> skills) {
        this.skills = skills != null ? new ArrayList<>(skills) : new ArrayList<>();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isPlaced() {
        return placed;
    }

    public void setPlaced(boolean placed) {
        this.placed = placed;
    }

    // Helpers
    public void addSkill(String skill) {
        if (skill == null)
            return;
        String s = skill.trim();
        if (!s.isEmpty() && skills.stream().noneMatch(k -> k.equalsIgnoreCase(s)))
            skills.add(s);
    }

    public boolean hasSkill(String skill) {
        if (skill == null)
            return false;
        String s = skill.trim();
        return skills.stream().anyMatch(k -> k.equalsIgnoreCase(s));
    }

    public boolean isValidEmail() {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean isValidCgpa() {
        return cgpa >= 0.0 && cgpa <= 10.0;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", course='" + course + '\'' +
                ", cgpa=" + cgpa +
                ", skills=" + skills +
                ", email='" + email + '\'' +
                ", placed=" + placed +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}