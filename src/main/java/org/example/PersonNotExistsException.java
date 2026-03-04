package org.example;


public class PersonNotExistsException extends Exception {
    public PersonNotExistsException(int museumCode, String timetable, String person) {
        super(museumCode + " ## " + timetable + " ## PersonNotExistsException: Person was not found in the group. ## (" + person + ")");
    }
}

