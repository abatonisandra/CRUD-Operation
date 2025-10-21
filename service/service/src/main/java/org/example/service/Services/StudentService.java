package org.example.service.Services;

import org.example.service.Models.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
//    private Map<Integer, Student> students = new HashMap<>();

    private List< Student> students = new ArrayList<>();

    public StudentService()
    {
        students.add( new Student(1, "sandra", 20));
        students.add(new Student(2, "comfy", 19));
        students.add( new Student(3, "abatoni", 22));

    }


    public List<Student> getAllStudents(){
        return students;
    }
    public Student getStudentById(int id){
        return students.stream().filter(student -> student.getId() == id).findFirst().orElse(null);
    }
    public void addStudent(Student student){
        students.add(student);
    }

   public void updateStudent(Student student) {
       students.set(students.indexOf(student), student);
    }

    public void updateStudentById(Student student) {
        students.set(students.indexOf(student), student);
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }
}
