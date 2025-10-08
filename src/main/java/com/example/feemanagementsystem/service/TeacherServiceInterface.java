package com.example.feemanagementsystem.service;

import com.example.feemanagementsystem.dto.request.TeacherWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

public interface TeacherServiceInterface {

    public ResponseEntity<ResponseDto> getAllTeacher();
    ResponseEntity<ResponseDto> updateTeacher(@Valid TeacherWithoutIdDto teacherdto, Long id);
    ResponseEntity<ResponseDto> getTeacherByEmail(String email);

    ResponseEntity<ResponseDto> deleteTeacherById(Long id);

    ResponseEntity<ResponseDto> createTeacher(@Valid TeacherWithoutIdDto teacherDto);
}
