package no.hvl.dat100.oppgave3;

import no.hvl.dat100.oppgave1.*;

public class Blogg {

	private Innlegg[] innleggtabell;
	private int nesteledig;

	public Blogg() {
		innleggtabell = new Innlegg[20];
		nesteledig = 0;
	}

	public Blogg(int lengde) {
		innleggtabell = new Innlegg[lengde];
		nesteledig = 0;
	}

	public int getAntall() {
		return nesteledig;
	}
	
	public Innlegg[] getSamling() {
		return innleggtabell;
	}
	
	public int finnInnlegg(Innlegg innlegg) {
		int i = 0;
		boolean funnet = false;
		
		while (i < nesteledig && !funnet) {
			if (innleggtabell[i].erLik(innlegg)) {
				funnet = true;
			} else {
				i++;
			}
		}
		
		if (funnet) {
			return i;
		} else {
			return -1;
		}
	}

	public boolean finnes(Innlegg innlegg) {
		int posisjon = finnInnlegg(innlegg);
		if (posisjon != -1) {
			return true;
		} else {
			return false;
		}
	}

	public boolean ledigPlass() {
		if (nesteledig < innleggtabell.length) {
			return true;
		} else {
			return false;
		}
	}
	
	public boolean leggTil(Innlegg innlegg) {
		boolean lagt_til = false;
		
		if (finnes(innlegg) == false && ledigPlass() == true) {
			innleggtabell[nesteledig] = innlegg;
			nesteledig++;
			lagt_til = true;
		}
		
		return lagt_til;
	}
	
	public String toString() {
		String resultat = nesteledig + "\n";
		
		for (int i = 0; i < nesteledig; i++) {
			resultat = resultat + innleggtabell[i].toString();
		}
		
		return resultat;
	}

	public void utvid() {
		Innlegg[] nyTabell = new Innlegg[innleggtabell.length * 2];
		
		for (int i = 0; i < nesteledig; i++) {
			nyTabell[i] = innleggtabell[i];
		}
		
		innleggtabell = nyTabell;
	}
	
	public boolean leggTilUtvid(Innlegg innlegg) {
		boolean lagt_til = false;
		
		if (finnes(innlegg) == true) {
			return false;
		}
		
		if (ledigPlass() == false) {
			utvid();
		}
		
		innleggtabell[nesteledig] = innlegg;
		nesteledig++;
		lagt_til = true;
		
		return lagt_til;
	}
	
	public boolean slett(Innlegg innlegg) {
		int posisjon = finnInnlegg(innlegg);
		
		if (posisjon == -1) {
			return false;
		}
		
		for (int i = posisjon; i < nesteledig - 1; i++) {
			innleggtabell[i] = innleggtabell[i + 1];
		}
		
		innleggtabell[nesteledig - 1] = null;
		nesteledig--;
		
		return true;
	}
	
	public int[] search(String keyword) {
		int antall = 0;
		for (int i = 0; i < nesteledig; i++) {
			if (innleggtabell[i].toString().contains(keyword)) {
				antall++;
			}
		}
		
		// lage tabell
		int[] idTabell = new int[antall];
		int pos = 0;
		
		// legge inn id'ene
		for (int i = 0; i < nesteledig; i++) {
			if (innleggtabell[i].toString().contains(keyword)) {
				idTabell[pos] = innleggtabell[i].getId();
				pos++;
			}
		}
		
		return idTabell;
	}
}