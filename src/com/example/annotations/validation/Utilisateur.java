package com.example.annotations.validation;

public class Utilisateur {

	@NotNull
	@Length(min = 3, max = 50)
	private String nom;

	@NotNull
	private String email;

	@Length(min = 8)
	private String motDePasse;

	public Utilisateur(String nom, String email, String motDePasse) {
		this.nom = nom;
		this.email = email;
		this.motDePasse = motDePasse;
	}

	public String getNom() {
		return nom;
	}

	public String getEmail() {
		return email;
	}

	public String getMotDePasse() {
		return motDePasse;
	}

	public void setNom(String n) {
		this.nom = n;
	}

	public void setEmail(String e) {
		this.email = e;
	}

	public void setMotDePasse(String m) {
		this.motDePasse = m;
	}
}