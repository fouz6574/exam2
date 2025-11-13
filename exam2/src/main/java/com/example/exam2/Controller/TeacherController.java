package com.example.exam2.Controller;
import com.example.exam2.ApiResponse.ApiResponse;
import com.example.exam2.Model.Teacher;
import com.example.exam2.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/teacher")
public class TeacherController {

@Autowired

private final TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTeachers() {
        return ResponseEntity.status(200).body(teacherService.getAllTeachers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewTeacher(@RequestBody @Valid Teacher teacher, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        teacherService.addNewTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("teacher added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id, @RequestBody @Valid Teacher teacher, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (teacherService.updateTeacher(id, teacher)) {
            return ResponseEntity.status(200).body(new ApiResponse("teacher updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("teacher not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id) {
        if (teacherService.deleteTeacher(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("teacher deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("teacher not found"));
    }
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        Teacher teacher = teacherService.getById(id);
        if (teacher == null)

            return ResponseEntity.status(400).body(new ApiResponse("Not found"));


        return ResponseEntity.status(200).body(teacher);
    }

    @GetMapping("/get-salary/{salary}")
    public ResponseEntity<?> getSalary(@PathVariable int salary) {
        ArrayList<Teacher> teacher = teacherService.getSalary(salary);
        if (teacher == null)

            return ResponseEntity.status(400).body(new ApiResponse("Not found"));

        return ResponseEntity.status(200).body(teacher);
    }
}




