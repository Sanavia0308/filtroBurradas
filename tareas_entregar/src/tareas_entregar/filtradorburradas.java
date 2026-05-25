package tareas_entregar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class filtradorburradas {
	public static void main(String[] args) {
		 ArrayList<String> palabrasProhibidas = new ArrayList<>(Arrays.asList("caca", "culo", "pedo", "pis"));	
		 Scanner sc = new Scanner(System.in);
	        String linea;

	        System.out.println("Introduce tus mensajes, o pulsa . Para terminar:");

	        while (true) {
	            linea = sc.nextLine();
	            if (linea.equals(".")) {
	                break;
	            }
	            try {
	                leerlineaOK(linea, palabrasProhibidas);
	                System.out.println("OK");
	            } catch (BurradasNOException e) {
	                System.out.println(e.getMessage());
	            }
		}
	    System.out.println("Fin del programa");    
}
	public static void leerlineaOK(String linea,ArrayList<String> lista) throws BurradasNOException {
	    String lineaMinuscula = linea.toLowerCase();

	    for (String palabra : lista) {
	        if (lineaMinuscula.contains(palabra)) {
	            throw new BurradasNOException("Error no se permite lenguaje obsceno");
	        }
}
	}
	}

class BurradasNOException extends Exception{
	BurradasNOException (String mensaje) {
	        super(mensaje);
	    }
}