package com.example.feemanagementsystem.controller;


import com.example.feemanagementsystem.dto.request.TeacherWithIdDto;
import com.example.feemanagementsystem.dto.request.TeacherWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.entity.Users;
import com.example.feemanagementsystem.service.TeacherServiceInterface;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
    private TeacherServiceInterface teacherServiceInterface;

    @PostMapping("/createTeacher")
    public ResponseEntity<ResponseDto>createTeacher(@Valid @RequestBody TeacherWithoutIdDto teacherDto){
        return teacherServiceInterface.createTeacher(teacherDto);

    }

    @GetMapping("/getAllTeacher")
    public ResponseEntity<ResponseDto>getAllTeacher(){
        return teacherServiceInterface.getAllTeacher();
    }
    @PutMapping("/updateTeacher")
    public ResponseEntity<ResponseDto>updateTeacher(@Valid @RequestBody TeacherWithoutIdDto teacherdto, @RequestParam Long id){
        return teacherServiceInterface.updateTeacher(teacherdto,id);
    }
    @GetMapping("/getByEmail")
    public ResponseEntity<ResponseDto>getTeacherByEmail(@RequestParam String email){
        return teacherServiceInterface.getTeacherByEmail(email);
    }

    @DeleteMapping("/deleteById")
    public ResponseEntity<ResponseDto>deleteTeacherById(@RequestParam Long id){
        return teacherServiceInterface.deleteTeacherById(id);
    }
}
