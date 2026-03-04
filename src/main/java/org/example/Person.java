package org.example;

import java.util.Objects;

public class Person {
    protected String surname;
    protected String name;
    protected String role;
    protected int age;
    protected String email;

    public Person(String surname, String name, String role) {
        this.surname = surname;
        this.name = name;
        this.role = role;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }
    public int getAge() {
        return age;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "surname=" + surname +
                ", name=" + name +
                ", role=" + role +
                ", age=" + age +
                ", email=" + (email.equals("N/A") ? "null" : email);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return age == person.age &&
                Objects.equals(surname, person.surname) &&
                Objects.equals(name, person.name);
    }


    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }
}
