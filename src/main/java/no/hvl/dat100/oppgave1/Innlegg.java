package no.hvl.dat100.oppgave1;

import no.hvl.dat100.common.TODO;

public abstract class Innlegg {

    // Oppgave 1 a) - Deklarering av private objektvariable
    private int id;
    private String bruker;
    private String dato;
    private int likes;

    
    public Innlegg() {
        
    }

    // Oppgave 1 b) - Konstruktør 1: Setter likes til 0
    public Innlegg(int id, String bruker, String dato) {
        this.id = id;
        this.bruker = bruker;
        this.dato = dato;
        this.likes = 0; // Setter likes til 0 som spesifisert
    }

    // Oppgave 1 b) - Konstruktør 2: Setter alle fire variabler
    public Innlegg(int id, String bruker, String dato, int likes) {
        this.id = id;
        this.bruker = bruker;
        this.dato = dato;
        this.likes = likes;
    }

    // --- Oppgave 1 c) - Get- og set- metoder for id, bruker og dato ---

    public int getId() {
        return id;
    }

    
    public void setId(int id) {
        this.id = id;
    }

    public String getBruker() {
        return bruker;
    }

    public void setBruker(String bruker) {
        this.bruker = bruker;
    }

    public String getDato() {
        return dato;
    }

    public void setDato(String dato) {
        this.dato = dato;
    }

    // --- Andre metoder ---

    // Oppgave 1 c) - get-metode for likes
    public int getLikes() {
        return likes;
    }

    // Oppgave 1 d) - Metoden doLike()
    public void doLike() {
        likes++;
    }

    // Oppgave 1 f) - Metoden erLik(Innlegg innlegg)
    public boolean erLik(Innlegg innlegg) {
        return this.id == innlegg.id;
    }

    // Oppgave 1 e) - Metoden toString()
    @Override
    public String toString() {
        // Returnerer strengen på formatet: "ID\nBruker\nDato\nLikes\n"
        return id + "\n" + bruker + "\n" + dato + "\n" + likes + "\n";
    }

    
    public String toHTML() {
        throw new UnsupportedOperationException(TODO.method());
    }
}