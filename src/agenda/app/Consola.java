package agenda.app;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Consola {
	private Scanner sc;
    public Consola() {
        this.sc = new Scanner(System.in);
    }
    public void cerrar() {
        this.sc.close();
    }
    private void cleanInput() {
		sc.nextLine();
	}
    public void escribirLinea(String texto) {
        System.out.println(texto);
    }
    public void escribir(String texto) {
        System.out.print(texto);
    }
    public String leerTexto(String mensaje) {
    	String value = "";
    	escribirLinea(mensaje);
		value = sc.nextLine();
		return value.trim();
    }
    public String leerTextoNoVacio(String mensaje) {
    	String value = "";
    	escribirLinea(mensaje);
		do {
			value = sc.nextLine();
			if (value.trim().isEmpty()) {
				System.out.printf("%sNo puedes introducir una cadena vacía, debe contener al menos un caracter.%s\n", "\u001B[31m", "\u001B[0m");
			}
		} while (value.trim().isEmpty());
		return value.trim();
    }
    public int leerEntero(String mensaje) {
        escribirLinea(mensaje);
        int value=0;
		boolean error;
		do {
			try {
				value = sc.nextInt();
				error = false;
			} catch (InputMismatchException e) {
				System.out.printf("%sEl valor del integer debe ser de tipo númerico entero y comprendido entre el rango %d - %d.%s\n", "\u001B[31m", Integer.MIN_VALUE, Integer.MAX_VALUE, "\u001B[0m");
				error = true;
			} finally {
				cleanInput();
			}
		} while (error);
		return value;
        
    }
    public int leerEnteroRango(String mensaje, int min, int max) {
    	int value = 0;
		do {
			value = leerEntero(mensaje);
			if (value < min || value > max) {
				System.out.printf("%sEl valor del integer debe estar comprendido entre %d y %d (ambos incluidos).%s\n", "\u001B[31m",min, max, "\u001B[0m");
			}
		} while (value < min|| value > max);
		return value;
    }
}
