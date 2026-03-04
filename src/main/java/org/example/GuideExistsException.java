package org.example;


public class GuideExistsException extends Exception {
    public GuideExistsException(int museumCode, String timetable, String guide) {
        super(museumCode + " ## " + timetable + " ## GuideExistsException: Guide already exists. ## (new guide: " + guide + ")");
    }
}

