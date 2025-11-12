package no.hvl.dat100.oppgave2;

public class Bilde extends Tekst {

    // Objektvariabel for URL
    private String url;

    // Konstruktør 1: Uten likes
    public Bilde(int id, String bruker, String dato, String tekst, String url) {
        // Kaller Tekst-konstruktøren som setter likes = 0
        super(id, bruker, dato, tekst);
        this.url = url;
    }

    // Konstruktør 2: Med likes
    public Bilde(int id, String bruker, String dato, int likes, String tekst, String url) {
        // Kaller Tekst-konstruktøren som tar likes
        super(id, bruker, dato, likes, tekst);
        this.url = url;
    }

    // Get-metode
    public String getUrl() {
        return url;
    }

    // Set-metode
    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        // Bruker super.toString() for å få tekststrengen fra Tekst-klassen (som inkluderer Innlegg-data)
        // Format: BILDE\nID\nBruker\nDato\nLikes\ntekst\nurl\n
        String tekstStreng = super.toString();

        // Må erstatte TEKST\n med BILDE\n
        return tekstStreng.replaceFirst("TEKST", "BILDE") + url + "\n";
    }

    // Metoden nedenfor er kun for valgfri oppgave 6
    public String toHTML() {
        // Oppbeholdt for fremtidige oppgaver
        return null;
    }
}