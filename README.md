
## Flow-ul Codului

### Database:
    - este definita cu design pattern-ul Singleton => este unica
    - metoda addMuseum: 
        - verfica daca muzeul are toate informatiile necesare( 18 elem) si daca nu arunca IndexOutOfBoundsException
        - apoi extrage informatiile muzeului din parts[] si construieste un obiect Location si unul Museum folosind Builder Pattern
        - adauga apoi museul in set-ul museums
        - prinde exceptiile daca este cazul si returneaza un mesaj
    - metoda findMuseum:
        - parcurge set-ul museums si cauta muzeul curent dupa cod si il returneaza daca il gaseste
    - metoda findGroup:
        - cauta grupul in set-ul groups dupa museumCode si timetable
        - daca il gaseste il returneaza, daca nu arunca exceptia GroupNotExistsException
    - metoda addGroup:
        - incearca sa gaseasca grupul in set-ul groups folosind findGroup
        - daca nu il gaseste creeaza el grupul
    - metodele addGroups si addMuseums adauga colectii intregi in baza de date
    - metoda clearDatabase sterge toate muzeele și grupurile din baza de date

### Group:
    - metoda addGuide:
        - verifica daca persoana primita ca ghid este profesor. Daca nu, aruncam GuideTypeException
        - verificam daca exista deja un ghid, daca da aruncam GuideExistsException
        - setam noul ghid si returnam mesajul
    - metoda resetGuide: verificam daca ghidul exista si il resetam la null
    - metoda addMember:
        - verficam daca grupul are deja 10 membri, daca da aruncam GroupThresholdException
        - adaugam membrul si returnma mesajul
    - metoda removeMember:
        - verificam daca membrul exista in grup si in caz contrar aruncam removeMember
        - il eliminam din lista si returnam mesajul
    - metoda findGuide:
        - daca persoana cautata nu este profesor returnam GuideTypeException
        - verificam daca ghidul curent este acelasi cu persoana cautata , daca nu returnam un mesaj
        - daca ghidul este gasit returnam mesaj de suces
    - metoda findMember:
        - verificam daca persoana cautata este in lista de membri
        - returnam un mesaj de succes sau de eroare, in functie de rezultat.

### Museum:
    - foloseste design pattern-ul Builder si implementeaza Subject

### Location:
    - foloseste design pattern-ul Builder

### Person:
    - suprascriem metodele toString si equals pentru a le folosi

### Professor:
    - extinde Person suprascrie metoda toString adaugand atributele school si experience
    - implementeaza Observer si suprascrie functiile lui

### Student:
    - extinde Person si suprascrie metoda toString adaugand atributele school si studyYear

### PersonFactory:
    - metoda createPerson primeste informatii despre persoana si creeaza fie un Student, 
    fie un Professor, setandu-le atributele specifice
    - foloseste un switch pentru a decide tipul de obiect de creat 
    - seteaza varsta si email-ul pentru orice tip de persoana si apoi returneaza obiectul

### Main: 
    - utilizam Singleton Pattern pentru a obtine instanta unica a bazei de date Database
    - metoda Main:
        -  verificam numarul argumentelor care trebuie sa fie 2 sau 4
        - daca sunt 2 procesam un singur fisier cu comanda processFile si golim baza de date
        - daca sunt 4 procesam 3 fisier si dupa aceea golim baza de date
    - metoda processFile:
        - poate procesa orice tip de fisiere indiferent daca sunt museums, groups sau events,
        fiind mai flexibil si mai usor de implementat
        - primeste ca argument filePath si adauga extensia .in pt a obtine inputul
        - creaza apoi outputul adaugand extensia .out
        - citeste fiecare linie din fisier darsare peste prima linie deoarece contine antetul 
    fisierului
        - proceseaza fiecare comanda din fisier si rezultatele sunt salvate intr-o lista
        - scriem lista rezultata in output cu functia writeFile
    - metoda processCommand:
        - imparte linia in campuri folosind separatorul | si extrage tipul comenzii si atributele
        - folosind un switch se apeleaza fiecare comanda
    - metoda createPersonFromParts : foloseste Factory Pattern (PersonFactory)pt a transforma sirul
    de caractere intr-un obiect Person
    - metoda processAddMuseum: apeleaza metoda addMuseum() din Database pentru a adauga un muzeu in 
    sistem
    - metoda processAddGuide: 
        - creeaza ghidul folosind createPersonFromParts()
        - adauga grupul in baza de date daca nu exista deja cu metoda addGroup
        - asociaza ghidul grupului si apoi il marcheaza ca observer
        - prinde GuideTypeException sau GuideExistsException aruncate in addGuide
    - processRemoveGuide: 
        - ghidul este eliminat atat din grup cat si din lista observatorilor muzeului
        - prinde GroupNotExistsException aruncata de findGroup
    - processAddMember:
        - creeaza un membru (vizitator) folosind createPersonFromParts
        - cauta grupul in baza de date Adauga membrul in grup si verifica daca nu s-a depasit limita 
        de 10 membri
        - prinde exceptiile GroupNotExistsException aruncata de findGroup si GroupThresholdException
    aruncata de addMember 
    - processRemoveMember:
        - creeaza persoana care trebuie eliminata
        - cauta grupul in baza de date cu findGroup si prinde GroupNotExistsException la sfarsit
        - elimina membrul daca acesta exista in grup cu removeMember
        - daca membrul nu exista, arunca PersonNotExistsException
    - processFindMember:
        - creeaza persoana pe care dorim sa o gasim si ii cauta grupu in baza de date
        - cauta membrul in grup cu findMember si returneaza un mesaj daca l am gasit sau nu
        - findGroup din nou arunca GroupNotExitsException
    - processFindGuide:
        - asemanator cu processFindMember doar ca apeleaza functia findGuide din Group
    -  processAddEvent:
        - cauta muzeul in baza de date dupa cod
        - daca muzeul a fost gasit notifica observatorii lui cu metoda notifyObservers si salveaza
        mesajele intr-o lista
        - apoi construieste rezultatul cu StringBuilder si il returneaza
    - metoda readFile:
        - deschide fisierul din filePath si il citeste linie cu linie
        - foloseste BufferedReadrer pt a citi datele mai eficient
        - adauga fiecare linie in lista lines pe care o returneaza la final
    - metoda writeFile:
        - deschide fisierul de output din filePath si si scrie in el continutul din lines
        - foloseste BuferedWriter pt a scrie datele mai eficient
        - campul true la FileWriter se asigura ca datele nu sunt suprascrise.

### Exceptii:
    - toate exceptiile contin in constructor museumCode si timetable si genereaza mesajel specifice 
    pt fiecare eroare
    - exceptia GroupNotExistsException are in constructor si campul command si personInfo pentru a afisa 
    in cazul comenzilor processRemoveMember si processAddMember si comanda care nu a putut fi efectuata si
    datele persoanei, din cauza ca grupul nu a fost creat(ghidul nu a fost adaugat inaintea membrilor).
    -pentru restul comenzilor aceste campuri nu fac nimic.


## Design-patterns

### Singleton:
    - Database este clasa folosita pentru a simula o baza de date. Ea a trebuit creata folosind un design pattern care previne 
    instantierea multipla. Folosind Singleton am asigurat acest lucru. In main am creat o unica instanta Databse folosind metoda 
    getDatabase, care creeaza o instanta unica doar la prima apelare, impiedicand astfel crearea mai multor baze de date. 
    Toate operatiile facute asupra bazei de date, de adaugare, de stergere, de cautare, au fost realizate pe aceasta baza de date. In 
    plus, toate muzeele, grupurile si evenimentele au fost gestionate in acelasi loc si astfel nicio informatie nu a fost pierduta.

### Builder:
    - In enunt am observat ca clasele Museum si Location au atribute obligatorii si atribute optionale. Daca am fi implementat  
    clasele normal, toate atributele trebuiau incluse si constructorul ar fi fost foarte incarcat si codul greu de inteles. Astfel, 
    pt a avea un constructor mai flexibil si mai simplificat, am ales sa folosesc design pattern-ul Builder pentru a implementa 
    aceste doua clase. Pentru fiecare obiect sunt setate doar atributele necesare, iar codul este mai clar. Sunt setate 
    doar atributele relevante, fara campuri inutile.

    - Pentru a implementa design-pattern-ul am definit clasele fiecare cu cate 
    un constrctor privat cu toate atributele. Apoi am creat clasa MuseumBuilder/LocationBuilder in care doar atributele obligatorii
    sunt definite ca final. Constructorul builder-ului impune setararea atributelor obligatorii, kiar cele optionale le-am setat 
    inafara lui prin metode. Obiectul Museum?Location este construit cu build(). Avantajul il reprezinta folosirea method chaining 
    prin care setam atributele foarte simplu si eficient. 

### Factory:
    - In proiect clasele Professor si student sunt subclase ale Person. Pentru a trata comenzile din cadrul fisierelor groups
    in care manipulam membri si ghizi, am ales sa creez cate o persoana cu datele date in comanda si apoi sa aplic operatiile fie de 
    adaugare, stergere sau cautare pe obiectul creat. Astfel, in implementarea comenzilor as fi avut multe blocuri de if-else pt ca
    existau comenzi destinate ghizilor de exemplu care primeau ca parametri un student (ghidul trebuia sa fie profesor). Pentru a   
    scapa de aceasta implementare am ales sa creez clasa PersonFactory, care foloseste design pattern-ul Factory. In metoda createPerson
    din clasa folosind un switch determinam fie un student, fie un profesor, bazandu-ma pe type-ul primit ca parametru. Folosesec aici 
    campul experienceOrStudyYear pentru a le lua la comun. Metoda createPerson din clasa PersonFactory este apelata apoi in main de metoda
    CreatePersonFromParts. Asa, in cadrul fiecarei comenzi se va crea o persoana bazandu-ne pe parametrii dati, fara a fi nevoie de 
    blocuri multiple de if-else in fiecare. Fiecare comnada va gestiona apoi cum vrea studentul/profesorul.

### Observer
    - In cadrul testului 7 muzeele trimit muzeele trimit notificari catre ghizi despre evenimente. Cu design pattern-ul Observer putem defini 
    o realtie unul - la mai multi intre Profesori (ghizi) si Muzee astfel incat atunci cand un Muzeu isi schimba starea, profesorul (ghidul) 
    este notificat imediat. Am facut legatura Muzeu - Subject si Profesor (ghid) - Obsever. Acest design pattern este potrivit pentru aceasta
    operatiune deoarece simplifica gestionarea notificarilor dintre muzeu si ghizi, permitand adaugarea si eliminarea observatorilor fara 
    mari modificari. Implementarea s-a realizat astfel:

    - Muzeul implementeaza interfata Subject si reprezinta obiectul care notifica observatorii cand apare un eveniment. Am suprascris in 
    ea metodele void addObserver(Observer observer), void removeObserver(Observer observer) si List<String> notifyObservers(String message). 
    De asemenea, am adaugam campul "private final Set<Observer> observers" pt a tine cont de toti ghizii care apartin de muzeul curent.
    In implementarea metodei notifyObservers  cream o lista unde vom stoca notificarile, parcurgem toti ghizii inregistrati la muzeu si apoi 
    apelam metoda receiveNotification() pt fiecare ghid. Notificarea este salvata in lista si apoi lista este returnata. 

    - Professor implementeaza interfata Obsever. El suprascrie metoda String receiveNotification(String message); ( un fel de update) din 
    interfata. In clasa professor am creat si metoda markAsObserver(Database database, int museumCode) pentru a inregistra un profesor drept 
    observator cu addObserver din Museum pt muzeul dat ca parametru. In main apelam aceasta metoda in processAddGuide si astfel dupa ce 
    adaugam un profesor ca ghid il marcam si ca observator.De asemenea, avem si metoda removeAsObserver(Database database, int museumCode), 
    care foloseste metoda removeObsever din Museum pt a elimina observatorul muzeului.O folosim in comanda processRemoveGuide din main dupa 
    ce resetam ghidul.

    - Comanda processAddEvent din main se foloseste de aceasta implementare pt a realiza notificarile. Se extrage codul muzeului si mesajul 
    evenimentului. Muzeul este apoi cautat in baza de date. dupa, se apeleaza notifyObservers(message), care returneaza o listă de notificari.
    Rezultatul final este construit cu StringBuilder, concatenand notificarile.


## Functionalitati remarcabile

### Idee principala
        M-am gandit sa implementez o functionalitate care adauga recenzii muzeului. Fiecare membru al grupului poate adauga o recenzie
    muzeului vizitat alcatuita dintr-un rating si un mesaj. Vom avea astfel comanda ADD REVIEW pe care o vom intalni in fisierele de tipul groups. 
    Cand se va adauga un nou rating se va face media intre toate rating-urile de dinainte si cel nou si la procesarea comenzii vom afisa rezultatul. 
    Comanda ar arata astfel "ADD REVIEW|Mihai|Popescu|4|7300203|10-12!" si la afisare sa fie: "7300203 ## review added : new rating: 4.5".
    Rating-ul trebuie sa fie un numar natural intre 1 si 5. De asemenea trebuie sa verficam daca persoana care vea sa lase recenzia este membru al 
    grupului.Daca nu se respecta aceaste conditii nu se adauga rating-ul la medie. Daca grupul nu exista aruncam exceptia GroupNotExistsException 
    ca la celelalte comenzi. Astfel s-ar adauga urmatoarea clasa si metodele

    Clasa Review:
    - contine campurile:  private final String author; private final int rating;

    Clasa Museum:
    - private int reviewCount = 0; // numarul de recenzii lasate
    - private double averageRating = 0.0; // media ratingurilor
    - private void updateAverageRating(); // face media rating-urilor
    - public double getAverageRating(); // returneaza rating-ul
    - public int getReviewCount(); // returneaza numarul de recenzii

    Clasa Group:
    - public boolean isMember(String name); // verfica daca membrul apartine grupului

    Clasa Main:
    - private static String processAddReview(String[] parts) // procesarea comenzii

