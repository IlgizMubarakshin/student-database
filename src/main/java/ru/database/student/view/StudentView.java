package ru.database.student.view;

import ru.database.student.controller.StudentController;
import ru.database.student.dto.DeleteStudentDTO;
import ru.database.student.dto.GetStudentDTO;
import ru.database.student.dto.SaveStudentDTO;
import ru.database.student.model.Student;

import java.time.LocalDate;
import java.util.Scanner;

import static ru.database.student.util.DateUtils.formatStringToDate;

public class StudentView {
    private final static StudentController studentController = new StudentController();


    public static void runInterface(){
        System.out.println("-----------------------------------");
        System.out.println("1. Найти студента");
        System.out.println("2. Удалить студента");
        System.out.println("3. Добавить студента");

        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        try {
            choice = scanner.nextInt();
        } catch (NumberFormatException exception) {
            System.out.println("Введите корректные данные!");
            runInterface();
        }

        if (choice == 1){ // Найти студента
            String value = getStudent();
            System.out.println(value);
            runInterface();

        }else if (choice == 2) { // Удаляем студента
            boolean isDeleted = deleteStudent();

            if (isDeleted) {
                System.out.println("Студент успешно удален!");
            } else {
                System.out.println("Ошибка при удалении студента!");
            }
            runInterface();

        }else if (choice == 3) { //Добавляем студента
            boolean isSaved = saveStudent();

            if (isSaved) {
                System.out.println("Студент успешно создан!");
            }else {
                System.out.println("Ошибка при создании студента!");
            }
            runInterface();

        }else {
            System.out.println("Введите корректные данные!");
            runInterface();
        }
    }

    private static String getStudent(){
        System.out.println("Введите серию паспорта");
        Scanner scanner = new Scanner(System.in);
        String seria = scanner.nextLine();

        System.out.println("Введите номер паспорта");
        scanner = new Scanner(System.in);
        String number = scanner.nextLine();

        GetStudentDTO getStudentDTO = new GetStudentDTO(seria, number);
        return studentController.getStudent(getStudentDTO);
    }

    private static boolean deleteStudent(){
        System.out.println("Введите серию паспорта");
        Scanner scanner = new Scanner(System.in);
        String seria = scanner.nextLine();

        System.out.println("Введите номер паспорта");
        scanner = new Scanner(System.in);
        String number = scanner.nextLine();

        DeleteStudentDTO deleteStudentDTO = new DeleteStudentDTO(seria, number);
        return studentController.deleteStudent(deleteStudentDTO);
    }

    private static boolean saveStudent() {
        System.out.println("Введите серию паспорта");
        Scanner scanner = new Scanner(System.in);
        String seria = scanner.nextLine();

        System.out.println("Введите номер паспорта");
        scanner = new Scanner(System.in);
        String number = scanner.nextLine();

        System.out.println("Введите адрес");
        scanner = new Scanner(System.in);
        String address = scanner.nextLine();

        System.out.println("Введите имя");
        scanner = new Scanner(System.in);
        String name = scanner.nextLine();

        System.out.println("Введите фамилию");
        scanner = new Scanner(System.in);
        String lastName = scanner.nextLine();

        System.out.println("Введите дату рождения в формате ГГГГ-ММ-ДД");
        scanner = new Scanner(System.in);
        String birthDate = scanner.nextLine();
        LocalDate birthDateFormated = formatStringToDate(birthDate);

        System.out.println("Введите место рождения");
        scanner = new Scanner(System.in);
        String birthPlace = scanner.nextLine();

        System.out.println("Введите название факультета");
        scanner = new Scanner(System.in);
        String facultyName = scanner.nextLine();

        System.out.println("Введите номер телефона");
        scanner = new Scanner(System.in);
        String phoneNumber = scanner.nextLine();

        System.out.println("Введите эл.почту");
        scanner = new Scanner(System.in);
        String eMail = scanner.nextLine();

        SaveStudentDTO saveStudentDTO =
                new SaveStudentDTO(name, lastName, seria, number, birthDateFormated,
                        birthPlace, facultyName, phoneNumber, eMail, address);

        return studentController.saveStudent(saveStudentDTO);
    }

}
