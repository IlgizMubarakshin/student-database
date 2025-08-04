package ru.database.student.controller;

import ru.database.student.dto.DeleteStudentDTO;
import ru.database.student.dto.GetStudentDTO;
import ru.database.student.dto.SaveStudentDTO;
import ru.database.student.model.Faculty;
import ru.database.student.model.Student;
import ru.database.student.service.StudentService;
import ru.database.student.service.impl.StudentServiceImpl;

import static ru.database.student.database.Database.FACULTIES;
import static ru.database.student.validation.StudentValidation.validateSeriaAndNumber;

public class StudentController {

    StudentService studentService = new StudentServiceImpl();

    public String getStudent(GetStudentDTO studentDTO){
        String validationMsg = validateSeriaAndNumber(studentDTO.getSeria(), studentDTO.getNumber());
        if (validationMsg == null) {
            return studentService.getStudent(studentDTO.getSeria(), studentDTO.getNumber());
        } else {
            return validationMsg;
        }
    }

    public boolean deleteStudent(DeleteStudentDTO studentDTO){
        String validationMsg = validateSeriaAndNumber(studentDTO.getSeria(), studentDTO.getNumber());
        if (validationMsg == null) {
            return studentService.deleteStudent(studentDTO.getSeria(), studentDTO.getNumber());
        } else {
            return false;
        }
    }

    public boolean saveStudent(SaveStudentDTO saveStudentDTO){

        Faculty faculty =  FACULTIES
                .stream()
                .filter(facValue -> facValue.getName().equals(saveStudentDTO.getFacultyName()))
                .findFirst()
                .orElse(null);
        if (faculty != null) {
            return studentService.saveStudent(saveStudentDTO.getName(),
                    saveStudentDTO.getLastName(),
                    saveStudentDTO.getSeria(),
                    saveStudentDTO.getNumber(),
                    saveStudentDTO.getBirthDate(),
                    saveStudentDTO.getBirthPlace(),
                    faculty,
                    saveStudentDTO.getPhoneNumber(),
                    saveStudentDTO.getEMail(),
                    saveStudentDTO.getAddress());
        }else {
            return false;
        }
    }
}
