package no.hvl.dat100.oppgave2;

import no.hvl.dat100.oppgave1.Innlegg;

public class Tekst extends Innlegg {

    // Objektvariabel for tekst
    private String tekst;

    // Standard tom konstruktør (ikke spesifikt krevet, men god praksis)
    public Tekst() {
        super();
    }

    // Konstruktør 1: Uten likes, setter likes til 0 via super()
    public Tekst(int id, String bruker, String dato, String tekst) {
        // Kaller Innlegg(id, bruker, dato) som setter likes = 0
        super(id, bruker, dato);
        this.tekst = tekst;
    }

    // Konstruktør 2: Med likes
    public Tekst(int id, String bruker, String dato, int likes, String tekst) {
        // Kaller Innlegg(id, bruker, dato, likes)
        super(id, bruker, dato, likes);
        this.tekst = tekst;
    }

    // Get-metode
    public String getTekst() {
        return tekst;
    }

    // Set-metode
    public void setTekst(String tekst) {
        this.tekst = tekst;
    }

    @Override
    public String toString() {
        // Bruker super.toString() for å få de arvede variablene
        // Format: "TEKST\n" + super.toString() (som er ID\nBruker\nDato\nLikes\n) + "tekst\n"
        return "TEKST\n" + super.toString() + tekst + "\n";
    }

    // Metoden nedenfor er kun for valgfri oppgave 6
    public String toHTML() {
        // Oppbeholdt for fremtidige oppgaver
        return null;
    }
}