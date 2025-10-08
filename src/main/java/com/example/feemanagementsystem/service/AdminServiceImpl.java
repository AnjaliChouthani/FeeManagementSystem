package com.example.feemanagementsystem.service;

import com.example.feemanagementsystem.config.SecurityConfig;
import com.example.feemanagementsystem.dto.request.FeeStructureWithIdDto;
import com.example.feemanagementsystem.dto.request.FeeStructureWithoutIdDto;
import com.example.feemanagementsystem.dto.request.TeacherWithIdDto;
import com.example.feemanagementsystem.dto.request.TeacherWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.entity.FeeStructure;
import com.example.feemanagementsystem.entity.Teacher;
import com.example.feemanagementsystem.entity.Users;
import com.example.feemanagementsystem.enums.Role;
import com.example.feemanagementsystem.exception.AppException;
import com.example.feemanagementsystem.helper.EmailSender;
import com.example.feemanagementsystem.helper.HelperMethod;
import com.example.feemanagementsystem.repository.AdminRepository;
import com.example.feemanagementsystem.repository.TeacherRepository;
import com.example.feemanagementsystem.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AdminServiceImpl implements AdminServiceInterface {


    Logger logger= LoggerFactory.getLogger(AdminServiceImpl.class);
    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private SecurityConfig config;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HelperMethod helperMethod;

    @Override
    public ResponseEntity<ResponseDto> createNewFeeStructure(FeeStructureWithoutIdDto feeStructureDto) {

        Optional<FeeStructure>feeStructure=adminRepository.findByStandard(feeStructureDto.getStandard());
        if (feeStructure.isPresent())  throw new AppException("Already existed fee structure ", HttpStatus.BAD_REQUEST);


        //fee dto to  entity
        FeeStructure details=new FeeStructure();
        details.setYear(feeStructureDto.getYear());
        details.setExamFee(feeStructureDto.getExamFee());
        details.setOtherCharges(feeStructureDto.getOtherCharges());
        details.setMonthlyFee(feeStructureDto.getMonthlyFee());
        details.setStandard(feeStructureDto.getStandard());
        Double tfee=feeStructureDto.getExamFee()+feeStructureDto.getMonthlyFee()*12+feeStructureDto.getOtherCharges();
        details.setTotalFee(tfee);
        //saved the fee structure into the db
          FeeStructure savedFeeStructure=adminRepository.save(details);


        //entity to dto
        FeeStructureWithIdDto feeStructureWithIdDto=new FeeStructureWithIdDto();
        feeStructureWithIdDto.setStandard(savedFeeStructure.getStandard());
        feeStructureWithIdDto.setExamFee(savedFeeStructure.getExamFee());
        feeStructureWithIdDto.setMonthlyFee(savedFeeStructure.getMonthlyFee());
        feeStructureWithIdDto.setId(savedFeeStructure.getId());
        feeStructureWithIdDto.setYear(savedFeeStructure.getYear());
        feeStructureWithIdDto.setOtherCharges(savedFeeStructure.getOtherCharges());
        feeStructureWithIdDto.setTotalFee(savedFeeStructure.getTotalFee());

        //response
        ResponseDto responseDto=new ResponseDto();
        responseDto.setMessage("created successfully fee structure ");
        responseDto.setError(false);
        HashMap<String, Object>meta=new HashMap<>();
        meta.put("data",feeStructureWithIdDto);
        responseDto.setMeta(meta);
        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseDto> getAllFeeStructure() {

        List<FeeStructure> feeStructureList=adminRepository.findAll();

        if (feeStructureList.isEmpty()){
            throw new AppException("No fee structured exist ",HttpStatus.NOT_FOUND);
        }

        //entity to dto

        List<FeeStructureWithIdDto>dtoList=feeStructureList.stream().
                map(feeStructure -> {
                    FeeStructureWithIdDto dto=new FeeStructureWithIdDto();
                    dto.setId(feeStructure.getId());
                    dto.setStandard(feeStructure.getStandard());
                    dto.setYear(feeStructure.getYear());
                    dto.setMonthlyFee(feeStructure.getMonthlyFee());
                    dto.setExamFee(feeStructure.getExamFee());
                    dto.setOtherCharges(feeStructure.getOtherCharges());
                    dto.setTotalFee(feeStructure.getTotalFee());
                    return dto;
                }).toList();

        //response
        ResponseDto responseDto=new ResponseDto();
        responseDto.setError(false);
        responseDto.setMessage("Successfully retrived fee structure ");
        HashMap<String,Object>metaData=new HashMap<>();
        metaData.put("student list",dtoList);
         responseDto.setMeta(metaData);
         return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }


}
