package Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Model.StudentModel;
 

@RestController
@RequestMapping("/students")
public class StudentClass {

    private List<StudentModel> studentList = new ArrayList<>();

    // Add new student
    @PostMapping
    public String addStudent(@RequestBody StudentModel student) {
        studentList.add(student);
        return "Student added successfully";
    }

    // View all students
    @GetMapping
    public List<StudentModel> getAllStudents() {
        return studentList;
    }

    // View student by ID
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (StudentModel student : studentList) {
            if (student.getId() == id) {
                return student;
            }
        }
        return "Student not found";
    }

    // Update student
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody StudentModel updatedStudent) {
        for (StudentModel student : studentList) {
            if (student.getId() == id) {
                student.setName(updatedStudent.getName());
                student.setCourse(updatedStudent.getCourse());
                return "Student updated successfully";
            }
        }
        return "Student not found";
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (StudentModel student : studentList) {
            if (student.getId() == id) {
                studentList.remove(student);
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }
}