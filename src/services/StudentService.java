package services;

import model.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, Student updatedStudent) {
        Student existingStudent = findStudentById(id);
        if (existingStudent == null) {
            return false;
        }

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setAge(updatedStudent.getAge());
        existingStudent.setCourse(updatedStudent.getCourse());
        existingStudent.setCgpa(updatedStudent.getCgpa());
        existingStudent.setSkills(updatedStudent.getSkills());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setPlaced(updatedStudent.isPlaced());

        return true;
    }

    public boolean deleteStudent(int id) {
        Student student = findStudentById(id);
        if (student == null) {
            return false;
        }
        students.remove(student);
        return true;
    }

    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getName() != null && student.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(student);
            }
        }
        return result;
    }

    public List<Student> searchByCourse(String course) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getCourse() != null && student.getCourse().equalsIgnoreCase(course)) {
                result.add(student);
            }
        }
        return result;
    }

    public List<Student> searchBySkill(String skill) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.hasSkill(skill)) {
                result.add(student);
            }
        }
        return result;
    }

    public void sortByCgpa() {
        students.sort(Comparator.comparingDouble(Student::getCgpa).reversed());
    }

    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortById() {
        students.sort(Comparator.comparingInt(Student::getId));
    }
}