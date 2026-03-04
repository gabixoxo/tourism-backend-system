package org.example;

public class Professor extends Person implements Observer {
    private int experience;
    private String school;

    public Professor(String surname, String name, String role) {
        super(surname, name, role);
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getSchool() {
        return school;
    }

    public int getExperience() {
        return experience;
    }

    @Override
    public String toString() {
        return super.toString() + ", school=" + school + ", experience=" + experience;
    }

    // metoda prin care marcam profesorul ca observator
    public void markAsObserver(Database database, int museumCode) {
        Museum museum = database.findMuseum(museumCode);
        if (museum != null) {
            museum.addObserver(this);
        }
    }

    // metoda prin care, daca stergem ghidul , crestem si calitatea lui de observator
    public void removeAsObserver(Database database, int museumCode) {
        Museum museum = database.findMuseum(museumCode);
        if (museum != null) {
            museum.removeObserver(this);
        }
    }


    @Override
    public String receiveNotification(String message) {
        return "To: " + getEmail() + " ## " + message;
    }

}