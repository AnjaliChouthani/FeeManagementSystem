package com.example.feemanagementsystem.service;


import com.example.feemanagementsystem.dto.request.SearchDto;
import com.example.feemanagementsystem.dto.request.StudentWithIdDto;
import com.example.feemanagementsystem.dto.request.StudentWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import org.springframework.http.ResponseEntity;

public interface StudentServiceInterface {


    public ResponseEntity<ResponseDto> createStudent(StudentWithoutIdDto studentWithoutIdDto);

   public ResponseEntity<ResponseDto> getAllStudent();

    ResponseEntity<ResponseDto> getStudentBySpecificStandard(String currStandard);

    ResponseEntity<ResponseDto> deleteStudent(SearchDto searchDto);

    ResponseEntity<ResponseDto> updateStudent(StudentWithoutIdDto student,Long id);
}
