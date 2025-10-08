package com.example.feemanagementsystem.controller;

import com.example.feemanagementsystem.dto.request.SearchDto;
import com.example.feemanagementsystem.dto.request.StudentWithIdDto;
import com.example.feemanagementsystem.dto.request.StudentWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.service.StudentServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentServiceInterface studentServiceInterface;

    @PostMapping("/createStudent")
    public ResponseEntity<ResponseDto> createStudent(@RequestBody StudentWithoutIdDto studentWithoutIdDto){
        return studentServiceInterface.createStudent(studentWithoutIdDto);
    }
    @GetMapping("/getAllStudent")
    public ResponseEntity<ResponseDto>getAllStudent(){
        return studentServiceInterface.getAllStudent();
    }
    @GetMapping("/getStudentBySpecificStandard/{currStandard}")
    public ResponseEntity<ResponseDto>getStudentBySpecificStandard(@PathVariable String currStandard){
        return studentServiceInterface.getStudentBySpecificStandard(currStandard);
    }

    @DeleteMapping("/deleteStudent")
    public ResponseEntity<ResponseDto>deleteStudent(@RequestBody SearchDto searchDto){
        return studentServiceInterface.deleteStudent(searchDto);
    }
    @PutMapping("/updateStudent")
    public ResponseEntity<ResponseDto>updateStudent(@RequestBody StudentWithoutIdDto student,@RequestParam Long id){
        return studentServiceInterface.updateStudent(student,id);
    }
}
