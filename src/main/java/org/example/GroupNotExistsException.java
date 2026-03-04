package org.example;

public class GroupNotExistsException extends Exception {

    // pentru aceasta exceptie avem nevoie de campul command si personInfo pentru a afisa in cazul comenzilor processRemoveMember si processAddMember
    // si comanda care nu a putut fi efectuata si datele persoanei, din cauza ca grupul nu a fost creat(ghidul nu a fost adaugat inaintea membrilor)

    public GroupNotExistsException(int museumCode, String timetable, String personInfo, String command) {
        super(museumCode + " ## " + timetable + " ## GroupNotExistsException: Group does not exist. ## ("
                + (command.equalsIgnoreCase("REMOVE MEMBER") ? "removed member: " : "new member: ")
                + personInfo + ")");
    }
}
