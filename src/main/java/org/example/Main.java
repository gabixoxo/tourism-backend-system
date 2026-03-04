package org.example;
import java.io.*;
import java.util.*;

public class Main {

    // utilizam Singleton Pattern pentru a obtine instanta unica a bazei de date
    private static final Database database = Database.getDatabase();
    public static void main(String[] args) {

        if (args.length != 2 && args.length != 4) {
            return;
        }

        try {
            // cazul pentru testele 1-6 in care intrarea in main contine doar pathType si filePath
            if (args.length == 2) {
                processFile(args[0], args[1]);
                database.clearDatabase(); // golim baza de date dupa ce terminam cu fiecare fisier
            } else {
                // cazul pentru testul 7 cand avem 3 filePath pt muzeee, grupuri si evenimente
                // apelam metoda processFile de 3 ori pt fiecare tip
                processFile(args[0], args[1]);
                processFile(args[0], args[2]);
                processFile(args[0], args[3]);
                database.clearDatabase(); // golim abia la sfarsit baza de date pt a pastra toate informatiile
            }
        } catch (IOException e) {
            System.out.println("Error processing files: " + e.getMessage());
        }
    }

    // comanda processFile poate fi folosita pt orice pathType si filePath
    private static void processFile(String pathType, String filePath) throws IOException {
        if (!filePath.endsWith(".in")) { // filePath-ul primit este de fapt numele fisierului de input fara extensia de .in
            filePath += ".in"; // cream astfel fisierul de input
        }
        String outputFilePath = filePath.replace(".in", ".out"); // fisierul de output va avea aceeasi denumire, dar cu extensia .out

        List<String> lines = readFile(filePath);
        List<String> results = new ArrayList<>(); // rezultatul obtinut in urma procesarii toate comenzilor din fisier
        boolean isFirstLine = true;

        for (String line : lines) {
            if (isFirstLine) {
                isFirstLine = false; // prima linie va fi mereu antetul si nu se afla comenzi pe ea
                continue;
            }
            String result = processCommand(pathType, line); // rezultatul in urma procesarii unei comenzi
            if (result != null) {
                results.add(result);
            }
        }

        writeFile(outputFilePath, results); // scriem in output
    }

    private static String processCommand(String pathType, String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        String[] parts = line.split("\\|"); // impartim linia dupa simbolul | ca sa obtinem campurile
        String command = parts[0].trim(); // extragem comanda din linie

        switch (command) {
            case "ADD MUSEUM":
                return processAddMuseum(parts,line);
            case "ADD GUIDE":
                return processAddGuide(parts);
            case "ADD MEMBER":
                return processAddMember(parts);
            case "REMOVE MEMBER":
                return processRemoveMember(parts);
            case "REMOVE GUIDE":
                return processRemoveGuide(parts);
            case "FIND GUIDE":
                return processFindGuide(parts);
            case "FIND MEMBER":
                return processFindMember(parts);
            case "ADD EVENT":
                return processAddEvent(parts);
            default:
                return "Unknown command: " + line;
        }
    }


    // vom folosi aceasta functie care se foloseste de PersonFactory pt a crea ori entitati de student ori de profesor
    // care vor fi ori ghizi or membri
    private static Person createPersonFromParts(String[] parts) {
        return PersonFactory.createPerson(
                parts[1].trim(), parts[2].trim(), parts[3].trim(),
                Integer.parseInt(parts[4].trim()), parts[5].trim().isEmpty() ? "null" : parts[5].trim(),
                parts[6].trim(), Integer.parseInt(parts[7].trim()), parts[8].trim()
        );
    }

    private static String processAddMuseum(String[] parts, String line) {
        return database.addMuseum(parts, line); // obiecul muzeu este constuit si adaugat in baza de date cu metoda addMseum
    }


    private static String processAddMember(String[] parts) {
        try {
            int museumCode = Integer.parseInt(parts[9].trim());
            String timetable = parts[10].trim();
            Person member = createPersonFromParts(parts);
            Group group = database.findGroup(museumCode, timetable, member, "ADD MEMBER"); // cautam grupul in baza de date
            return group.addMember(member);

        } catch (GroupNotExistsException | GroupThresholdException e) {
            return e.getMessage();
        }
    }

    private static String processAddGuide(String[] parts) {
        try {
            int museumCode = Integer.parseInt(parts[9].trim());
            String timetable = parts[10].trim();
            Person guide = createPersonFromParts(parts);

            Group group = database.addGroup(museumCode, timetable, guide, "ADD GUIDE"); // adaugam grupul in data de baze
            String result = group.addGuide(guide); // adaugam ghidul in group
            // de fiecare data cand adaugam un ghid il adaugam si ca observer al muzeelor care corespund pentru a ne ajuta sa trimitem notificari
            ((Professor) guide).markAsObserver(database, museumCode);
            return result;    // am folosit acest result pt a marca ghidul ca observator inainte sa returnam

        } catch (GuideTypeException | GuideExistsException e) {
            return e.getMessage();
        }
    }

    private static String processRemoveMember(String[] parts) {
        try {
            int museumCode = Integer.parseInt(parts[9].trim());
            String timetable = parts[10].trim();
            Person member = createPersonFromParts(parts); // cautam grupul si apoi stergem membrul din el daca exista
            Group group = database.findGroup(museumCode, timetable, member, "REMOVE MEMBER");

            return group.removeMember(member);

        } catch (GroupNotExistsException | PersonNotExistsException e) {
            return e.getMessage();
        }
    }

    private static String processRemoveGuide(String[] parts) {
        try {
            int museumCode = Integer.parseInt(parts[9].trim());
            String timetable = parts[10].trim();
            Person guide = createPersonFromParts(parts);

            Group group = database.findGroup(museumCode, timetable, guide, "REMOVE GUIDE"); // cautam grupul si apoi resetam ghidul
            //folosim acest result pt a nu returna imediat resetGuide si a putea da remove la observer
            String result =  group.resetGuide(guide);
            ((Professor) guide).removeAsObserver(database, museumCode);
            return result;
        }  catch (GroupNotExistsException e) {
            return e.getMessage();
        }
    }

    private static String processAddEvent(String[] parts) {
        int museumCode = Integer.parseInt(parts[1].trim());
        String message = parts[2].trim();
        Museum museum = database.findMuseum(museumCode); // cautam muzeul in baza de date dupa codul primit ca parametru si il returnam
        List<String> notifications = museum.notifyObservers(message); // notifcam fiecare observator al muzeului gasit si punem intr-o lista

        // concatenam toate notifacrile cu String Builder si apoi le returnam pt a les scrie in fisier
        StringBuilder result = new StringBuilder();
        for (String notification : notifications) {
            result.append(notification).append("\n");
        }
        return result.toString().trim();
    }

    private static String processFindMember(String[] parts) {
        try {
            int museumCode = Integer.parseInt(parts[9].trim());
            String timetable = parts[10].trim();
            Person member = createPersonFromParts(parts);

            Group group = database.findGroup(museumCode, timetable, member, "FIND MEMBER");
            return group.findMember(member);

        } catch (GroupNotExistsException e) {
            return e.getMessage();
        }
    }

    private static String processFindGuide(String[] parts) {
        try {
            int museumCode = Integer.parseInt(parts[9].trim());
            String timetable = parts[10].trim();
            Person guide = createPersonFromParts(parts);

            Group group = database.findGroup(museumCode, timetable, guide, "FIND GUIDE");

            return group.findGuide(guide);

        } catch (GroupNotExistsException | GuideTypeException e) {
            return e.getMessage();
        } catch (NumberFormatException e) {
            return "[ERROR] Invalid numeric data: " + e.getMessage();
        }
    }

    // functia de citire din fisier
    private static List<String> readFile(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }

    // functia de scriere in fisier
    private static void writeFile(String filePath, List<String> lines) throws IOException {
        File outputFile = new File(filePath);
        try (BufferedWriter br = new BufferedWriter(new FileWriter(outputFile, true))) {
            for (String line : lines) {
                br.write(line);
                br.newLine();
            }
        }
    }


    // PENTRU FUNCTIONALITATEA NOUA DE RECENZII:
    private static String processAddReview(String[] parts) {
        try {
            int museumCode = Integer.parseInt(parts[4].trim());
            double rating = Double.parseDouble(parts[3].trim());

            Group group = database.findGroup(museumCode, parts[5].trim(), null, "ADD REVIEW");
            Museum museum = database.findMuseum(museumCode);

            if (!group.isMember(parts[1].trim() + " " + parts[2].trim())) {
                rating = 0.0;
            }

            museum.addReview(rating);
            return museumCode + " ## review added : new rating: " + String.format("%.1f", museum.getAverageRating());

        } catch (GroupNotExistsException e) {
            return e.getMessage();
        }
    }


}