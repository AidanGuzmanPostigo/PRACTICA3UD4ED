package agenda.app;
import agenda.dominio.*;
public class GestorAgenda {
	private Consola consola;
	private Agenda agenda;
	public GestorAgenda(Consola consola, Agenda agenda) {
		this.consola = consola;
		this.agenda = agenda;
	}
	public void agregarContacto(Consola consola, Agenda agenda) {
		String nombre = consola.leerTextoNoVacio("Nombre: ");
        String apellidos = consola.leerTextoNoVacio("Apellidos: ");
        String email = consola.leerTexto("Email (opcional): ");
        Contacto nuevo = agenda.crearContacto(nombre, apellidos, email);
        crearDireccion(nuevo);
        crearTelefonos(nuevo);
        System.out.println("Contacto añadido con ID " + nuevo.getId());
	}
	private void crearDireccion(Contacto contacto) {
		 consola.escribirLinea("\n--- Dirección ---");
	        TipoVia tipoVia = elegirTipoVia();
	        int numero = consola.leerEntero("Número: ");
	        String bloque = consola.leerTexto("Bloque (opcional): ");
	        String escalera = consola.leerTexto("Escalera (opcional): ");
	        String portal = consola.leerTexto("Portal (opcional): ");
	        String letra = consola.leerTexto("Letra (opcional): ");
	        contacto.definirDireccion(tipoVia, numero, bloque, escalera, portal, letra);
	}
	private void crearTelefonos(Contacto contacto) {
		int cuantos = consola.leerEntero("¿Cuántos teléfonos quieres añadir ahora? (0..n): ");
        int i = 0;
        while (i < cuantos) {
        	consola.escribirLinea("\n--- Teléfono ---");
            String numero = consola.leerTextoNoVacio("Número de teléfono: ");
            TipoTelefono tipo = elegirTipoTelefono();
            contacto.agregarTelefono(numero, tipo);
            i++;
        }
	}
  /**
   * Muestra por consola todos los contactos de la agenda.
   * Si la agenda está vacía, muestra un mensaje informativo.
   */


  /**
   * Solicita un texto de búsqueda y muestra los contactos cuyo nombre o apellidos
   * coincidan con el texto indicado.
   */


  /**
   * Solicita el ID de un contacto y, si existe, lo elimina de la agenda.
   * Muestra por consola si la operación ha tenido éxito o no.
   */


  /**
   * Solicita el ID de un contacto y añade un nuevo teléfono si el contacto existe.
   * Si no existe, muestra un mensaje informativo.
   */

	private TipoVia elegirTipoVia() {
        consola.escribirLinea("Tipo de vía:");
        TipoVia[] valores = TipoVia.values();
        int i = 0;
        while (i < valores.length) {
            consola.escribirLinea((i + 1) + ") " + valores[i]);
            i++;
        }

        int opcion = consola.leerEnteroRango("Elige tipo (1-" + valores.length + "): ", 1, valores.length);
        return valores[opcion - 1];
    }
	private TipoTelefono elegirTipoTelefono() {
		consola.escribirLinea("Tipo de teléfono:");
        TipoTelefono[] valores = TipoTelefono.values();
        int i = 0;
        while (i < valores.length) {
            consola.escribirLinea((i + 1) + ") " + valores[i]);
            i++;
        }
        int opcion = consola.leerEnteroRango("Elige tipo (1-" + valores.length + "): ", 1, valores.length);
        return valores[opcion - 1];
	}
}