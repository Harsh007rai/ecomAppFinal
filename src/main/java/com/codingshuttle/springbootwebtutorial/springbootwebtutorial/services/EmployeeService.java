package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.services;

import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntity;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.exceptions.ResourceNotFoundException;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.repositories.EmployeeRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    /*Constructor Injection*/
    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

//    public EmployeeDTO getEmployeeById(Long id){
//        EmployeeEntity employeeEntity =  employeeRepository.findById(id).orElse(null);
//        ModelMapper mapper = new ModelMapper();
//        return mapper.map(employeeEntity, EmployeeDTO.class);
//    }

    /*READ OPERATION*/
    public Optional<EmployeeDTO> getEmployeeById(Long id){
//        Optional<EmployeeEntity> employeeEntity =  employeeRepository.findById(id);
//        return employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity1, EmployeeDTO.class);
        return employeeRepository.findById(id)
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class));
    }

    /*READ ALL OPERATION*/
    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
       return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class)).toList();
    }

/*CREATE OPERATION*/
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeEntity) {
        EmployeeEntity saveEmpEntity = modelMapper.map(employeeEntity, EmployeeEntity.class);
        EmployeeEntity inputEmployeeEntity =  employeeRepository.save(saveEmpEntity);
        return modelMapper.map(inputEmployeeEntity, EmployeeDTO.class);
    }

    /*UPDATE OPERATION*/
    // suppose when we're trying to update an employee with certain id & if that's not present on our database then we can either throw an exception or create a new employee with that id.
    public EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO employeeDTO) {
        boolean exists = employeeRepository.existsById(employeeId);
      isExistByEmployeeId(employeeId);
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }

    /*PATCH OPERATION*/
    // key : In the updates map first argument is the key that we want to update and Object contains the fields that we want to update
    public EmployeeDTO updatePartialEmployeeById(Map<String, Object> updates, Long employeeId) {
        isExistByEmployeeId(employeeId);
       EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).orElse(null);
        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findRequiredField(EmployeeEntity.class, field);
            fieldToBeUpdated.setAccessible(true);
            assert employeeEntity != null;
            ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
        });

        assert employeeEntity != null;
        return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);
    }

    /*DELETE OPERATION*/
    public boolean deleteEmployeeById(Long employeeId) {
        isExistByEmployeeId(employeeId);
        employeeRepository.deleteById(employeeId);
        return true;
    }

    public void isExistByEmployeeId(Long employeeId){
        boolean exists = employeeRepository.existsById( employeeId);
        if(!exists){
            throw new ResourceNotFoundException("Employee was not found with id: " + employeeId);
        }
    }
}
