package com.example.annotations;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AnnotationProcessor {

	// Étape 5 : lire @Author
	public static void processClass(Class<?> clazz) {
		System.out.println("Classe analysée : " + clazz.getSimpleName());

		if (clazz.isAnnotationPresent(Author.class)) {
			Author a = clazz.getAnnotation(Author.class);
			System.out.println("  Auteur : " + a.name());
			System.out.println("  Date   : " + a.date());
		} else {
			System.out.println("  Pas d'annotation @Author");
		}

		// affiche toutes les annotations
		Annotation[] toutes = clazz.getAnnotations();
		System.out.println("  Total annotations : " + toutes.length);
	}

	// Étape 7 : lire @Log sur les méthodes
	public static void processMethods(Class<?> clazz) {
		System.out.println("\n Méthodes avec @Log ");
		Method[] methodes = clazz.getDeclaredMethods();

		for (Method m : methodes) {
			if (!m.isAnnotationPresent(Log.class))
				continue;

			Log info = m.getAnnotation(Log.class);
			System.out.println("  Méthode    : " + m.getName());
			System.out.println("    Message  : " + info.message());
			System.out.println("    Verbose  : " + info.verbose());
		}
	}

	// Étape 10 : lire les @Bug répétables
	public static void processBugs(Class<?> clazz) {
		System.out.println("\n Bugs signalés ");
		Bug[] liste = clazz.getAnnotationsByType(Bug.class);

		if (liste.length == 0) {
			System.out.println("  Aucun bug.");
			return;
		}

		for (Bug b : liste) {
			System.out.println("  #" + b.id() + " [" + b.status() + "] " + b.description());
		}
	}

	public static void main(String[] args) {
		processClass(AnnotatedClass.class);
		processMethods(AnnotatedClass.class);
	}
}