package org.cuatrovientos.ed.Cadena;

public class Cadena {
	
	
	public int longitud(String cadena) {
		return cadena.length();
	}
	
	public int vocales(String cadena) {
		String vocales = "aeiou";
		int numVocales = 0;
	
		for (int i = 0; i < cadena.length(); i++ ) {
			char c = cadena.charAt(i);
			if( vocales.indexOf(c) != -1) {
				numVocales += 1;
			}
			
		}
		return numVocales;
	}
	public String invertir(String cadena) {
		String inverted = "";
		
		for(int i = cadena.length() - 1; i >= 0; i --) {
			inverted += cadena.charAt(i);
		}
		return inverted;
	}
	
	
	public int contarLetra(String cadena, char caracter) {
		int num = 0;
		
		for(int i= 0; i < cadena.length(); i++) {
			if (cadena.toLowerCase().charAt(i) == Character.toLowerCase(caracter)) {
				num += 1;
			}
		}
		return num;
	}
}

	


	

