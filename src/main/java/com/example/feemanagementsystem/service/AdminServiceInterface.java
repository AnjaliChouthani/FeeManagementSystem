package com.example.feemanagementsystem.service;


import com.example.feemanagementsystem.dto.request.FeeStructureWithoutIdDto;
import com.example.feemanagementsystem.dto.request.TeacherWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

public interface AdminServiceInterface {
    public ResponseEntity<ResponseDto> createNewFeeStructure(FeeStructureWithoutIdDto feeStructureDto);

    public ResponseEntity<ResponseDto> getAllFeeStructure();


}
