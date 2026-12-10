package com.example.annotations.validation;

import java.util.List;

public class ValidationTest {

	public static void main(String[] args) {
		Validateur v = new Validateur();

		//  Cas 1 : fonctionnement normal 
		Utilisateur u1 = new Utilisateur("Rina", "rina@example.com", "password123");
		afficherResultat("u1", v.valider(u1));

		// Cas 2 : nom trop court 
		Utilisateur u2 = new Utilisateur("Al", "al@example.com", "password123");
		afficherResultat("u2", v.valider(u2));

		// ---- Cas 3 : email manquant ----
		Utilisateur u3 = new Utilisateur("Bob", null, "password123");
		afficherResultat("u3", v.valider(u3));
	}

	private static void afficherResultat(String nom, List<String> erreurs) {
		if (erreurs.isEmpty()) {
			System.out.println(nom + " : OK");
		} else {
			System.out.println(nom + " : " + erreurs.size() + " erreur(s)");
			for (String e : erreurs)
				System.out.println("   - " + e);
		}
	}
}