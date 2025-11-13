package com.example.exam2.Controller;
import com.example.exam2.ApiResponse.ApiResponse;
import com.example.exam2.Model.Student;
import com.example.exam2.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    private StudentService studentService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllStudent() {
        return ResponseEntity.status(200).body(studentService.getAllStudent());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewStudent(@RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        studentService.addNewStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (studentService.updateStudent(id, student)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not updated"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id) {
        if (studentService.deleteStudent(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }


    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        Student student =studentService.getByName(name);
        if (student == null) return ResponseEntity.status(400).body(new ApiResponse("Not found"));
        return ResponseEntity.status(200).body(student);
    }

    @GetMapping("/major/{major}")
    public ResponseEntity<?> getByMajor(@PathVariable String major) {
        return ResponseEntity.status(200).body(studentService.getByMajor(major));
    }
}
