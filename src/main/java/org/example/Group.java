package org.example;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private final List<Person> members;
    private Professor guide = null;
    private final Integer museumCode;
    private final String timetable;

    public Group(Integer museumCode, String timetable) {
        this.museumCode = museumCode;
        this.timetable = timetable;
        this.members = new ArrayList<>();
    }

    public String addGuide(Person guide) throws GuideExistsException, GuideTypeException {
        if (!(guide instanceof Professor)) {
            throw new GuideTypeException(museumCode, timetable, guide.toString());
        }

        if (this.guide != null) {
            throw new GuideExistsException(museumCode, timetable, this.guide.toString());
        }

        this.guide = (Professor) guide;
        return museumCode + " ## " + timetable + " ## new guide: " + guide;
    }

    public String addMember(Person person) throws GroupThresholdException {
        if (members.size() >= 10) {
            throw new GroupThresholdException(museumCode, timetable, person.toString());
        }

        members.add(person);
        return museumCode + " ## " + timetable + " ## new member: " + person;
    }


    public String resetGuide(Person person) {
        String guideInfo = guide.toString();
        guide = null;
        return museumCode + " ## " + timetable + " ## removed guide: " + guideInfo;
    }

    public String removeMember(Person person) throws PersonNotExistsException {
        if (!members.contains(person)) {
            throw new PersonNotExistsException(museumCode, timetable, person.toString());
        }

        members.remove(person);
        return museumCode + " ## " + timetable + " ## removed member: " + person;
    }

    public String findGuide(Person person) throws GuideTypeException {
        if (!(person instanceof Professor)) {
            throw new GuideTypeException(this.museumCode, this.timetable, person.toString());
        }

        if (this.guide == null || !this.guide.equals(person)) {
            return this.museumCode + " ## " + this.timetable + " ## guide not exists: " + person;
        }
        return this.museumCode + " ## " + this.timetable + " ## guide found: " + person;
    }

    public String findMember(Person person) {
        if (members.contains(person)) {
            return this.museumCode + " ## " + this.timetable + " ## member found: " + person;
        }
        return this.museumCode + " ## " + this.timetable + " ## member not exists: " + person;
    }


    public int getMuseumCode() {
        return museumCode;
    }

    public String getTimetable() {
        return timetable;
    }

    // PENTRU FUNCTIONALITATEA NOUA DE RECENZII:
    public boolean isMember(String fullName) {
        for (Person member : members) {
            String memberFullName = member.getSurname() + " " + member.getName();
            if (memberFullName.equalsIgnoreCase(fullName)) {
                return true;
            }
        }
        return false;
    }


}