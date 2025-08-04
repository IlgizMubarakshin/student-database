package ru.database.student.database;

import ru.database.student.model.Faculty;
import ru.database.student.model.Passport;
import ru.database.student.model.Student;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Database {
    public final static Map<Passport, Student> STUDENTS = new HashMap<>();

    public final static List<Faculty> FACULTIES =
            List.of(new Faculty("Математический", "+79653251245", "math@mail.ru"),
                    new Faculty("Физики", "+79651238456", "fiz@mail.ru"),
                    new Faculty("Экономический", "+79563256548", "econom@mail.ru"));
}
