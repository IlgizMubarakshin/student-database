package ru.database.student.service.impl;

import ru.database.student.model.Faculty;
import ru.database.student.model.Passport;
import ru.database.student.model.Student;
import ru.database.student.service.StudentService;

import java.time.LocalDate;

import static ru.database.student.database.Database.FACULTIES;
import static ru.database.student.database.Database.STUDENTS;

public class StudentServiceImpl implements StudentService {

    @Override
    public String getStudent(String seria, String number) {
        Passport passport = STUDENTS.keySet()
                .stream()
                .filter(student -> student.getSeria().equals(seria) && student.getNumber().equals(number))
                .findFirst()
                .orElse(null);
        if (passport == null) {
            return "Студента с подобными данными в системе нет!";
        }
        return STUDENTS.get(passport).toString();
    }

    @Override
    public boolean deleteStudent(String seria, String number) {
        Passport passport = STUDENTS.keySet()
                .stream()
                .filter(student -> student.getSeria().equals(seria) && student.getNumber().equals(number))
                .findFirst()
                .orElse(null);

        if (passport == null) {
            return false;
        } else {
            STUDENTS.remove(passport);
            return true;
        }
    }

    @Override
    public boolean saveStudent(String name, String lastName, String seria, String number,
                               LocalDate birthDate, String birthPlace, Faculty faculty,
                               String phoneNumber, String eMail, String address) {

        Passport passport = new Passport(name, lastName, birthDate, birthPlace, seria, number);



        Student student = new Student(phoneNumber, eMail, address, faculty);

        STUDENTS.put(passport, student);

        return true;
    }
}
