package com.example.feemanagementsystem.service;


import com.example.feemanagementsystem.config.SecurityConfig;
import com.example.feemanagementsystem.dto.request.TeacherWithIdDto;
import com.example.feemanagementsystem.dto.request.TeacherWithoutIdDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.entity.Teacher;
import com.example.feemanagementsystem.entity.Users;
import com.example.feemanagementsystem.enums.Role;
import com.example.feemanagementsystem.exception.AppException;
import com.example.feemanagementsystem.helper.HelperMethod;
import com.example.feemanagementsystem.repository.TeacherRepository;
import com.example.feemanagementsystem.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherServiceInterface {



    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HelperMethod helperMethod;
    Logger logger= LoggerFactory.getLogger(TeacherServiceImpl.class);
    @Autowired
    private SecurityConfig config;

    @Override
    public ResponseEntity<ResponseDto> createTeacher(TeacherWithoutIdDto teacherDto) {
        if(teacherRepository.findByEmail(teacherDto.getEmail()).isPresent()){
            throw new AppException("already found email",HttpStatus.BAD_REQUEST);
        }
        //dto to teacher entity
        Teacher teacherEntity=new Teacher();
        teacherEntity.setName(teacherDto.getName());
        teacherEntity.setEmail(teacherDto.getEmail());
        teacherEntity.setSalary(teacherDto.getSalary());
        teacherEntity.setAddress(teacherDto.getAddress());
        teacherEntity.setSpecialisedSubject(teacherDto.getSpecialisedSubject());

        //dto to userEntity
        Users users=new Users();
        users.setEmail(teacherDto.getEmail());
        users.setName(teacherDto.getName());
        String username=helperMethod.generateUserName(teacherDto.getName());
        String rawPassword=helperMethod.generatePassword();
        logger.info("rawpassword {}",rawPassword);
        users.setUsername(username);
        users.setPassword(config.passwordEncoder().encode(rawPassword));
        logger.info(users.getPassword());
        users.setRole(Role.TEACHER);
        Users savedUser= userRepository.save(users);
        teacherEntity.setUsers(savedUser);
        Teacher savedTeacher=teacherRepository.save(teacherEntity);
        //now teacher entity to dto
        TeacherWithIdDto teacherWithIdDto=new TeacherWithIdDto();
        teacherWithIdDto.setId(savedTeacher.getId());
        teacherWithIdDto.setAddress(savedTeacher.getAddress());
        teacherWithIdDto.setSalary(savedTeacher.getSalary());
        teacherWithIdDto.setEmail(savedTeacher.getEmail());
        teacherWithIdDto.setSpecialisedSubject(savedTeacher.getSpecialisedSubject());
        teacherWithIdDto.setName(savedTeacher.getName());

        helperMethod.generateEmailStructure(savedUser,rawPassword);

        //now response
        ResponseDto responseDto=new ResponseDto();
        responseDto.setMessage("created teacher successfully");
        responseDto.setError(false);
        Map<String,Object>metaData=new HashMap<>();
        metaData.put("teacher details",teacherWithIdDto);
        responseDto.setMeta(metaData);
        return new ResponseEntity<>(responseDto,HttpStatus.CREATED);
    }
    @Override
    public ResponseEntity<ResponseDto> getAllTeacher(){
         List<Teacher>teacherList= teacherRepository.findAll();
         ResponseDto responseDto=new ResponseDto();
         if(teacherList.isEmpty()){
             responseDto.setMessage("No Teacher found ");
             responseDto.setError(true);
             responseDto.setMeta(null);
         }

         List<TeacherWithIdDto>teacherWithIdDtos=teacherList.stream().
                 map(teacher -> {
                     TeacherWithIdDto dto=new TeacherWithIdDto();
                     dto.setName(teacher.getName());
                     dto.setId(teacher.getId());
                     dto.setEmail(teacher.getEmail());
                     dto.setSalary(teacher.getSalary());
                     dto.setAddress(teacher.getAddress());
                     dto.setSpecialisedSubject(teacher.getSpecialisedSubject());
                     return dto;
                 }).toList();

         responseDto.setError(false);
         responseDto.setMessage("list of teacher are :- ");
         Map<String,Object> metaData=new HashMap<>();
         metaData.put("teacher_list",teacherWithIdDtos);
         responseDto.setMeta(metaData);
         return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
    @Override
    public ResponseEntity<ResponseDto> updateTeacher(@Valid TeacherWithoutIdDto teacherdto, Long id) {
        Optional<Teacher>teacherOptional=teacherRepository.findById(id);
        if(!teacherOptional.isPresent()){
                 throw new AppException("Id does not exist ",HttpStatus.NOT_FOUND,id);
        }
        //if exist  dto to entity
            Teacher teacher=teacherOptional.get();
        //update teacher details
        teacher.setName(teacherdto.getName());
        teacher.setEmail(teacherdto.getEmail());
        teacher.setSalary(teacherdto.getSalary());
        teacher.setSpecialisedSubject(teacherdto.getSpecialisedSubject());
        teacher.setAddress(teacherdto.getAddress());
       Teacher savedTeacher= teacherRepository.save(teacher);

//updated user also
        Users user=teacher.getUsers();
        if(user!=null){
            user.setEmail(savedTeacher.getEmail());
            user.setName(savedTeacher.getName());
            Users savedUser=userRepository.save(user);
        }
//entity to dto

ResponseDto responseDto=new ResponseDto();
responseDto.setMessage("successfully updated ");
HashMap<String,Object>metaData=new HashMap<>();
metaData.put("updated data ",teacherdto);
responseDto.setError(false);
responseDto.setMeta(metaData);
return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseDto> getTeacherByEmail(String email) {
       Optional<Teacher>optionalTeacher= teacherRepository.findByEmail(email);
       if(!optionalTeacher.isPresent()){
           throw new AppException("Not Found Any teacher",HttpStatus.NOT_FOUND,email);
       }

       Teacher teacherEntity=optionalTeacher.get();
       TeacherWithIdDto teacherWithIdDto=new TeacherWithIdDto();
       teacherWithIdDto.setId(teacherEntity.getId());
       teacherWithIdDto.setName(teacherEntity.getName());
       teacherWithIdDto.setSalary(teacherEntity.getSalary());
       teacherWithIdDto.setAddress(teacherEntity.getAddress());
       teacherWithIdDto.setSpecialisedSubject(teacherEntity.getSpecialisedSubject());
       teacherWithIdDto.setEmail(teacherEntity.getEmail());

       //response

        ResponseDto responseDto=new ResponseDto();
        responseDto.setMessage("teacher details ");
        responseDto.setError(false);
        HashMap<String,Object>metaData=new HashMap<>();
        metaData.put("teacher ",teacherWithIdDto);
        responseDto.setMeta(metaData);
        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }
@Transactional
    @Override
    public ResponseEntity<ResponseDto> deleteTeacherById(Long id) {
        Optional<Teacher>optionalTeacher= teacherRepository.findById(id);
        if(!optionalTeacher.isPresent()){
            throw new AppException("Not Found Any teacher",HttpStatus.NOT_FOUND,id);
        }
       Teacher teacherDetails= optionalTeacher.get();
         teacherDetails.setDeleted(true);
         if(teacherDetails.getUsers()!=null) {
             teacherDetails.getUsers().setDeleted(true);
         }
        teacherRepository.save(teacherDetails);
        ResponseDto responseDto=new ResponseDto();
        responseDto.setError(false);
        responseDto.setMeta(null);
        responseDto.setMessage("Deleted successfully");
        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }
}
