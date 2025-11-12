package no.hvl.dat100.oppgave4;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.File;

import no.hvl.dat100.oppgave3.*;

public class SkrivBlogg {

	public static boolean skriv(Blogg samling, String mappe, String filnavn) {
		
		boolean skrevet = false;
		
		try {
			String filbane = mappe + File.separator + filnavn;
			PrintWriter skriver = new PrintWriter(filbane);
			
			String innhold = samling.toString();
			skriver.print(innhold);
			
			skriver.close();
			skrevet = true;
			
		} catch (FileNotFoundException e) {
			System.out.println("Feil: " + e.getMessage());
			skrevet = false;
		}
		
		return skrevet;
	}
}