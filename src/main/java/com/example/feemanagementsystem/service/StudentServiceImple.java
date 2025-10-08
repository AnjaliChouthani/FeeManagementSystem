package com.example.feemanagementsystem.service;

import com.example.feemanagementsystem.config.SecurityConfig;
import com.example.feemanagementsystem.dto.request.SearchDto;
import com.example.feemanagementsystem.dto.request.StudentWithIdDto;
import com.example.feemanagementsystem.dto.request.StudentWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.entity.FeeStructure;
import com.example.feemanagementsystem.entity.Student;
import com.example.feemanagementsystem.entity.Users;
import com.example.feemanagementsystem.enums.CurrStatus;
import com.example.feemanagementsystem.enums.Role;
import com.example.feemanagementsystem.exception.AppException;
import com.example.feemanagementsystem.helper.HelperMethod;
import com.example.feemanagementsystem.repository.AdminRepository;
import com.example.feemanagementsystem.repository.StudentRepository;
import com.example.feemanagementsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentServiceImple implements StudentServiceInterface{
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AdminRepository adminRepository;

     @Autowired
     HelperMethod helperMethod;

     @Autowired
    SecurityConfig securityConfig;

     @Autowired
     private UserRepository userRepository;
    @Override
    public ResponseEntity<ResponseDto> createStudent(StudentWithoutIdDto studentWithoutIdDto) {

       Optional<Student>studentOptional= studentRepository.findByEmailAndCurrStandard(studentWithoutIdDto.getEmail(),studentWithoutIdDto.getCurrStandard());
       if(studentOptional.isPresent()){
           throw new AppException("already existed student ", HttpStatus.BAD_REQUEST);
       }
       //studentEntity
       Student student=new Student();
       student.setName(studentWithoutIdDto.getName());
       student.setAddress(studentWithoutIdDto.getAddress());
       student.setCurrStandard(studentWithoutIdDto.getCurrStandard());
       student.setFatherName(studentWithoutIdDto.getFatherName());
       student.setMotherName(studentWithoutIdDto.getMotherName());
       student.setPhoneNumber(studentWithoutIdDto.getPhoneNumber());
       student.setEmail(studentWithoutIdDto.getEmail());
       student.setCurrStatus(CurrStatus.RUNNING);
       //add feestructure & users
        Optional<FeeStructure> feeStructureOptional=adminRepository.findByStandard(studentWithoutIdDto.getCurrStandard());
        if (!feeStructureOptional.isPresent()){
            throw new AppException("Not found fee structure ",HttpStatus.NOT_FOUND);
        }
        student.setFeeStructure(feeStructureOptional.get());

        Users user=new Users();
        user.setName(studentWithoutIdDto.getName());
        user.setRole(Role.STUDENT);
        user.setEmail(studentWithoutIdDto.getEmail());
        String username=helperMethod.generateUserName(studentWithoutIdDto.getName());
        String password=helperMethod.generatePassword();
        user.setUsername(username);
        user.setPassword(securityConfig.passwordEncoder().encode(password));
        Users savedUser=userRepository.save(user);
        student.setUsers(user);
       Student savedStudent= studentRepository.save(student);
       //sent mail
           helperMethod.generateEmailStructure(savedUser,password);
        //entity to dto
        StudentWithIdDto studentWithIdDto=new StudentWithIdDto();
        studentWithIdDto.setId(student.getId());
         studentWithIdDto.setName(student.getName());
         studentWithIdDto.setEmail(student.getEmail());
         studentWithIdDto.setFatherName(student.getFatherName());
         studentWithIdDto.setMotherName(student.getMotherName());
         studentWithIdDto.setCurrStandard(student.getCurrStandard());
         studentWithIdDto.setAddress(student.getAddress());
         studentWithIdDto.setPhoneNumber(student.getPhoneNumber());
         studentWithIdDto.setCurrStatus(student.getCurrStatus());

         ResponseDto responseDto=new ResponseDto();
         responseDto.setMessage("successfully created student !");
         responseDto.setError(false);
         responseDto.setMeta(Map.of("student details",studentWithIdDto));
        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseDto> getAllStudent() {
         List<Student> studentList=studentRepository.findAll();

         if (studentList.isEmpty()){
             throw new AppException("No Student found ",HttpStatus.NOT_FOUND);
         }
         List<StudentWithIdDto>withIdDtoList=studentList.stream().map(
                 student -> {
                     StudentWithIdDto dtos = new StudentWithIdDto();
                     dtos.setName(student.getName());
                     dtos.setEmail(student.getEmail());
                     dtos.setId(student.getId());
                     dtos.setAddress(student.getAddress());
                     dtos.setCurrStandard(student.getCurrStandard());
                     dtos.setPhoneNumber(student.getPhoneNumber());
                     dtos.setMotherName(student.getMotherName());
                     dtos.setFatherName(student.getFatherName());
                     dtos.setCurrStatus(student.getCurrStatus());
                     return dtos;
                 }
         ).toList();
         //now prepare response

        ResponseDto responseDto=new ResponseDto();
        responseDto.setError(false);
        responseDto.setMessage("Total Student in a lincpay ");
        responseDto.setMeta(Map.of("students",withIdDtoList));
        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseDto> getStudentBySpecificStandard(String currStandard) {
      List<Student>studentList=studentRepository.findByCurrStandard(currStandard);

      if (studentList.isEmpty()){
          throw new AppException("No student found in a class ",HttpStatus.NOT_FOUND,currStandard);
      }
      List<StudentWithIdDto>withIdDtos=studentList.stream().map(s->{
          StudentWithIdDto studentDto=new StudentWithIdDto();
          studentDto.setId(s.getId());
          studentDto.setAddress(s.getAddress());
          studentDto.setName(s.getName());
          studentDto.setEmail(s.getEmail());
          studentDto.setPhoneNumber(s.getPhoneNumber());
          studentDto.setCurrStandard(s.getCurrStandard());
          studentDto.setCurrStatus(s.getCurrStatus());
          studentDto.setFatherName(s.getFatherName());
          studentDto.setMotherName(s.getMotherName());
          return studentDto;
      }).toList();

      ResponseDto responseDto=new ResponseDto();
      responseDto.setError(false);
      responseDto.setMessage("list of student ");
        HashMap<String,Object>metaData=new HashMap<>();
        metaData.put("class "+currStandard,withIdDtos);
        responseDto.setMeta(metaData);
      return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseDto> deleteStudent(SearchDto deleteDto) {
       Student optionalStudent=studentRepository.findByNameAndEmailAndCurrStandard(deleteDto.getName(),deleteDto.getEmail(),deleteDto.getCurrStandard()).orElseThrow(()->{
            throw new AppException("Not Found Student",HttpStatus.NOT_FOUND,deleteDto.getName());
        });

       optionalStudent.setDeleted(true);
       optionalStudent.setCurrStatus(CurrStatus.PASSOUT);

       if (optionalStudent.getUsers()!=null){
           optionalStudent.getUsers().setDeleted(true);
       }
       studentRepository.save(optionalStudent);
       StudentWithIdDto studentWithIdDto=new StudentWithIdDto();
       studentWithIdDto.setName(optionalStudent.getName());
       studentWithIdDto.setId(optionalStudent.getId());
       studentWithIdDto.setAddress(optionalStudent.getAddress());
       studentWithIdDto.setEmail(optionalStudent.getEmail());
       studentWithIdDto.setPhoneNumber(optionalStudent.getPhoneNumber());
       studentWithIdDto.setCurrStandard(optionalStudent.getCurrStandard());
       studentWithIdDto.setCurrStatus(optionalStudent.getCurrStatus());
       studentWithIdDto.setFatherName(optionalStudent.getFatherName());
       studentWithIdDto.setMotherName(optionalStudent.getMotherName());

       ResponseDto responseDto=new ResponseDto();
       responseDto.setMessage("delete successfully !");
       responseDto.setError(false);
       responseDto.setMeta(Map.of("deleted student details ",studentWithIdDto));
       return new ResponseEntity<>(responseDto,HttpStatus.OK);


    }

    @Override
    public ResponseEntity<ResponseDto> updateStudent(StudentWithoutIdDto student,Long id) {
      Student studentEntity= studentRepository.findById(id).orElseThrow(
              ()->{
                  throw new AppException("Not found id ",HttpStatus.NOT_FOUND);
              });
       int currClass= Integer.parseInt(studentEntity.getCurrStandard().replaceAll("\\D",""));
      int updateClass=Integer.parseInt(student.getCurrStandard().replaceAll("\\D",""));
ResponseDto responseDto=new ResponseDto();
      if(currClass>updateClass){
          responseDto.setError(true);
          responseDto.setMeta(Map.of("update filled wrong ",updateClass));
          responseDto.setMessage("your request sent invalid class which is smaller than your current class");
          return new ResponseEntity<>(responseDto,HttpStatus.BAD_REQUEST);
      }
      studentEntity.setName(student.getName());
      studentEntity.setEmail(student.getEmail());
      studentEntity.setAddress(student.getAddress());
      studentEntity.setPhoneNumber(student.getPhoneNumber());
      studentEntity.setMotherName(student.getMotherName());
      studentEntity.setFatherName(student.getFatherName());
      studentEntity.setCurrStandard(student.getCurrStandard());
      studentEntity.setCurrStatus(student.getCurrStatus());
      if(currClass<updateClass) {
          Optional<FeeStructure> feeStructure = adminRepository.findByStandard(student.getCurrStandard());
          if (!feeStructure.isPresent()) {
              throw new AppException("Not found fee structure", HttpStatus.NOT_FOUND, student.getCurrStandard());
          }
          studentEntity.setFeeStructure(feeStructure.get());
      }
      Users user=studentEntity.getUsers();
      if(user!=null) {
          user.setEmail(student.getEmail());
          user.setName(student.getName());
          userRepository.save(user);
      }
      studentEntity.setUsers(user);
      studentRepository.save(studentEntity);
      //entity to dto

        StudentWithIdDto studentWithIdDto=new StudentWithIdDto();
        studentWithIdDto.setId(studentEntity.getId());
        studentWithIdDto.setEmail(studentEntity.getEmail());
        studentWithIdDto.setName(studentEntity.getName());
        studentWithIdDto.setPhoneNumber(studentEntity.getPhoneNumber());
        studentWithIdDto.setAddress(studentEntity.getAddress());
        studentWithIdDto.setFatherName(studentEntity.getFatherName());
        studentWithIdDto.setMotherName(studentEntity.getMotherName());
        studentWithIdDto.setCurrStandard(studentEntity.getCurrStandard());
        studentWithIdDto.setCurrStatus(studentEntity.getCurrStatus());
      responseDto.setError(false);
      responseDto.setMessage("updated ! ");
      responseDto.setMeta(Map.of("student details ",studentWithIdDto));
      return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }
}
