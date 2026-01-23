package agenda.app;
import agenda.dominio.*;
import java.util.List;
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
	public void listarContactos() {
		List<Contacto> contactos = agenda.listarContactos();
        if (contactos.isEmpty()) {
            consola.escribirLinea("La agenda está vacía.");
        } else {
            for (Contacto c : contactos) {
            	consola.escribirLinea(c.toString());
            	consola.escribirLinea("---------------------------------");
            }
        }
	}
	public void buscarContacto() {
		String texto = consola.leerTextoNoVacio("Buscar por nombre/apellidos: ");
        List<Contacto> resultados = agenda.buscarPorNombre(texto);
        if (resultados.isEmpty()) {
        	consola.escribirLinea("No se encontraron contactos.");
        } else {
            for (Contacto c : resultados) {
            	consola.escribirLinea(c.toString());
            	consola.escribirLinea("---------------------------------");
            }
        }
	}
	public void borrarContacto() {
		int id = consola.leerEntero("ID del contacto a borrar: ");
        boolean borrado = agenda.eliminarContactoPorId(id);
        if (borrado) {
            System.out.println("Contacto borrado.");
        } else {
            System.out.println("No existe un contacto con ese ID.");
        }
	}
	public void agregarTelefono() {
		int id = consola.leerEntero("ID del contacto al que añadir teléfono: ");
        Contacto c = agenda.obtenerPorId(id);

        if (c == null) {
            System.out.println("No existe un contacto con ese ID.");
        } else {
            crearTelefonos(c);
            System.out.println("Teléfono añadido.");
        }
	}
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