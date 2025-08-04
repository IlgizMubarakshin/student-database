package ru.database.student.validation;

public class StudentValidation {
    public static String validateSeriaAndNumber(String seria, String number){
        if (seria.length() != 4) {
            return "Введите корректную серию паспорта!";
        }
        if (number.length() != 6) {
            return "Введите корректный номер паспорта!";
        }
        return null;
    }
}
