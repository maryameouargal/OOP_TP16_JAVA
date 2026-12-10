package com.example.annotations;

@Author(name = "marcus  Bosborn ", date = "2024-03-12")
public class AnnotatedClass {

	public void afficherInfo() {
		System.out.println("Classe marquée par @Author");
	}

	@Log(message = "Démarrage du module", verbose = true)
	public void init() {
		System.out.println("Initialisation...");
	}

	public static void main(String[] args) {
		new AnnotatedClass().afficherInfo();
	}
}