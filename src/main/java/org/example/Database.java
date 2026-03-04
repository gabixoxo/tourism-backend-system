package org.example;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Database {
    // Singleton design pattern

    private static Database database;
    private final Set<Museum> museums;
    private final Set<Group> groups;


    private Database() {
        this.museums = new HashSet<>();
        this.groups = new HashSet<>();
    }

    public static Database getDatabase() {
        if (database == null)
            database = new Database();
        return database;
    }


    public String addMuseum(String[] parts, String line) {
        try {
            // verifica daca numarul de atribute pt muzeu este corect
            if (parts.length < 18) {
                throw new IndexOutOfBoundsException(" ");
            }

            long code = Long.parseLong(parts[1].trim());
            String name = parts[2].trim();
            String county = parts[3].trim();
            String locality = parts[4].trim();

            // construieste un obiect Location si unul Museum folosind Builder Pattern
            Location location = new Location.LocationBuilder(county, null).build();
            Museum museum = new Museum.MuseumBuilder(name, code, 0, location).build();
            museums.add(museum); // adaugam muzeul in set
            return museum.toString();

        } catch (IndexOutOfBoundsException | NullPointerException | NumberFormatException e) {
            return "Exception: Data is broken. ## (" + line + ")";
        }
    }

    public void addMuseums(Collection<Museum> museumCollection) {
        museums.addAll(museumCollection);
    }

    public Museum findMuseum(int museumCode) {
        for (Museum museum : museums) {
            if (museum.getCode() == museumCode) {
                return museum;
            }
        }
        return null;
    }

    public Group findGroup(int museumCode, String timetable, Person person, String command) throws GroupNotExistsException {
        for (Group group : groups) {
            if (group.getMuseumCode() == museumCode && group.getTimetable().equals(timetable)) {
                return group;
            }
        }
        throw new GroupNotExistsException(museumCode, timetable, person.toString(), command );
    }

    public Group addGroup(int museumCode, String timetable, Person person, String command) {
        try {
            return findGroup(museumCode, timetable, person, command);
        } catch (GroupNotExistsException e) {
            Group newGroup = new Group(museumCode, timetable);
            groups.add(newGroup);
            return newGroup;
        }
    }

    public void addGroups(Collection<Group> groupCollection) {
        groups.addAll(groupCollection);
    }


    // metoda care goloeste baza de date dupa gestionarea unuor fisiere
    public void clearDatabase() {
        museums.clear();
        groups.clear();
    }



}

