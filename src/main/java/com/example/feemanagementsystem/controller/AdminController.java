package com.example.feemanagementsystem.controller;


import com.example.feemanagementsystem.dto.request.FeeStructureWithoutIdDto;
import com.example.feemanagementsystem.dto.request.TeacherWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.service.AdminServiceInterface;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController{
    @Autowired
    private AdminServiceInterface adminServiceInterface;


    @PostMapping("/create_new_fee_structure")
    public ResponseEntity<ResponseDto>createNewFeeStructure(@Valid @RequestBody FeeStructureWithoutIdDto feeStructureDto){
        return adminServiceInterface.createNewFeeStructure(feeStructureDto);
    }

    @GetMapping("/getFeeStructure")
    public ResponseEntity<ResponseDto>getAllFeeStructure(){
        return adminServiceInterface.getAllFeeStructure();
    }


}
