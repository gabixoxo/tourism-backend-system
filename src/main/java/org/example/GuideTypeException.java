package org.example;

public class GuideTypeException extends Exception {
    public GuideTypeException(int museumCode, String timetable, String guide) {
        super(museumCode + " ## " + timetable + " ## GuideTypeException: Guide must be a professor. ## (new guide: " + guide + ")");
    }
}

