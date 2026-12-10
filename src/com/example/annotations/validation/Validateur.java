package com.example.annotations.validation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validateur {

	public List<String> valider(Object obj) {
		List<String> erreurs = new ArrayList<>();
		Class<?> c = obj.getClass();

		for (Field f : c.getDeclaredFields()) {
			f.setAccessible(true);

			Object valeur;
			try {
				valeur = f.get(obj);
			} catch (IllegalAccessException e) {
				erreurs.add("Impossible de lire " + f.getName());
				continue;
			}

			checkNotNull(f, valeur, erreurs);
			checkLength(f, valeur, erreurs);
		}

		return erreurs;
	}

	// vérifie @NotNull
	private void checkNotNull(Field f, Object valeur, List<String> erreurs) {
		if (!f.isAnnotationPresent(NotNull.class))
			return;
		if (valeur != null)
			return;

		NotNull ann = f.getAnnotation(NotNull.class);
		erreurs.add(f.getName() + " : " + ann.message());
	}

	// vérifie @Length
	private void checkLength(Field f, Object valeur, List<String> erreurs) {
		if (!f.isAnnotationPresent(Length.class))
			return;
		if (!(valeur instanceof String))
			return;

		String texte = (String) valeur;
		Length ann = f.getAnnotation(Length.class);
		int taille = texte.length();

		boolean tropCourt = taille < ann.min();
		boolean tropLong = taille > ann.max();

		if (tropCourt || tropLong) {
			erreurs.add(f.getName() + " : " + ann.message() + " (taille=" + taille + ", attendu " + ann.min() + "-"
					+ ann.max() + ")");
		}
	}
}