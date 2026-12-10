package com.example.annotations;

@Bug(id = 5001, description = "Bouton mal aligné", status = "FIXED")
@Bug(id = 5002, description = "Chargement trop lent")
public class BuggyClass {

	public static void main(String[] args) {
		AnnotationProcessor.processBugs(BuggyClass.class);
	}
}