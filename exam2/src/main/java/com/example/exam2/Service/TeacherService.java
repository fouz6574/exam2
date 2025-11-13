package com.example.exam2.Service;

import com.example.exam2.Model.Student;
import com.example.exam2.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
public class TeacherService {


    ArrayList<Teacher> teachers = new ArrayList<>();

    public ArrayList<Teacher> getAllTeachers() {
        return teachers;
    }

    public void addNewTeacher(Teacher teacher) {
        teachers.add(teacher);
    }


    public boolean updateTeacher(String id, Teacher teacher) {
        for (int i = 0; i < teachers.size(); i++) {
            if (teachers.get(i).getId().equals(id)) {
                teachers.set(i, teacher);
                return true;
            }
        }
        return false;
    }

    public boolean deleteTeacher(String id) {
        for (int i = 0; i < teachers.size(); i++) {
            if (teachers.get(i).getId().equals(id)) {
                teachers.remove(i);
                return true;
            }
        }
        return false;
    }

    public Teacher getById(String id) {
        for (Teacher teacher : teachers) {
            if (teacher.getId().equalsIgnoreCase(id)) {
                return teacher;
            }
        }
        return null;
    }


    public ArrayList<Teacher> getSalary(int salary) {
        ArrayList<Teacher> sal = new ArrayList<>();
        for (Teacher teacher : teachers){
              if(teacher.getSalary()>=salary){
                    sal.add(teacher);
                   }
        }
        return sal;

    }
}







