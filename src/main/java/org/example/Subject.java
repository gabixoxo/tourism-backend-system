package org.example;

import java.util.List;

public interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    List<String> notifyObservers(String message);  // notifica observatorii si returneaza mesajele
}
