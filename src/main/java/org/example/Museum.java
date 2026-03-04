package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Museum implements Subject{
    private final String name;
    private final long code;
    private final long supervisorCode;
    private final Location location;

    private final Person manager;
    private final Integer foundingYear;
    private final String phoneNumber;
    private final String fax;
    private final String email;
    private final String url;
    private final String profile;

    private final Set<Observer> observers;
    // PENTRU FUNCTIONALITATEA NOUA DE RECENZII:
    private double averageRating = 0.0;
    private int reviewCount = 0;

    private Museum(MuseumBuilder builder) {
        this.name = builder.name;
        this.code = builder.code;
        this.supervisorCode = builder.supervisorCode;
        this.location = builder.location;
        this.manager = builder.manager;
        this.foundingYear = builder.foundingYear;
        this.phoneNumber = builder.phoneNumber;
        this.fax = builder.fax;
        this.email = builder.email;
        this.url = builder.url;
        this.profile = builder.profile;
        this.observers = new HashSet<>();
    }


    public static class MuseumBuilder {
        private final String name;
        private final long code;
        private final long supervisorCode;
        private final Location location;

        private Person manager;
        private Integer foundingYear;
        private String phoneNumber;
        private String fax;
        private String email;
        private String url;
        private String profile;

        public MuseumBuilder(String name, long code, long supervisorCode, Location location) {
            this.name = name;
            this.code = code;
            this.supervisorCode = supervisorCode;
            this.location = location;
        }


        public Museum build() {
            return new Museum(this);
        }

    }

    public long getCode() {
        return code;
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }


    public void addObserver(Observer observer) {
        observers.add(observer);
    }


    public List<String> notifyObservers(String message) {
        List<String> notifications = new ArrayList<>(); //

        for (Observer observer : observers) {
            String notification = observer.receiveNotification("Message: " + name + " (" + code + ") " + message);
            notifications.add(notification); // se salveaza astfel notificarea in list
        }
        return notifications;
    }


    @Override
    public String toString() {
        return code + ": " + name;
    }

    // PENTRU FUNCTIONALITATEA NOUA DE RECENZII:

    public void addReview(double newRating) {
        if (newRating < 1 || newRating > 5) {
            return;
        }

        averageRating = (averageRating * reviewCount + newRating) / (reviewCount + 1);
        reviewCount++;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public int getReviewCount() {
        return reviewCount;
    }


}