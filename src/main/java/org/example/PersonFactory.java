package org.example;

public class PersonFactory {
    public static Person createPerson(
            String surname, String name, String personType,
            int age, String email, String school,
            int experienceOrStudyYear, String role) {

        Person person = null;

        switch (personType) {
            case "student":
                Student student = new Student(surname, name, role);
                student.setSchool(school);
                student.setStudyYear(experienceOrStudyYear);
                person = student;
                break;
            case "profesor":
                Professor professor = new Professor(surname, name, role);
                professor.setSchool(school);
                professor.setExperience(experienceOrStudyYear);
                person = professor;
                break;
            default:
                break;
        }
        // setam varsta si emaiul pentru orice tip de persoana
        person.setAge(age);
        person.setEmail(email);

        return person;
    }
}
