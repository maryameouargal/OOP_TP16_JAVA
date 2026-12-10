package com.example.annotations;

public class StandardAnnotationsDemo {

	// Ancienne méthode, à ne plus utiliser
	@Deprecated(since = "1.2", forRemoval = true)
	public void methodeObsolete() {
		System.out.println("Cette méthode ne devrait plus être appelée");
	}

	@Override
	public String toString() {
		return "StandardAnnotationsDemo (exemple)";
	}

	public static void main(String[] args) {
		StandardAnnotationsDemo d = new StandardAnnotationsDemo();
		d.methodeObsolete(); 
		System.out.println(d); 
	}
}