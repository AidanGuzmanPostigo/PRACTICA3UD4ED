package agenda.app;


import java.util.List;

public class Menu {
	private Consola consola;
	public Menu(Consola consola) {
		this.consola = consola;
	}
	public void mostrar() {
		consola.escribirLinea("\n====== AGENDA (Consola) ======");
		consola.escribirLinea("1) Añadir contacto");
        consola.escribirLinea("2) Listar contactos");
        consola.escribirLinea("3) Buscar contacto");
        consola.escribirLinea("4) Borrar contacto por ID");
        consola.escribirLinea("5) Añadir teléfono a contacto");
        consola.escribirLinea("0) Salir");
        consola.escribirLinea("==============================");
	}
	public int leerOpcion() {
		int opcion = -1;
        do {
            mostrar();
            opcion = consola.leerEntero("Opción: ");
            if (opcion == 1) {
                

            } else if (opcion == 2) {
                List<Contacto> contactos = agenda.listarContactos();
                if (contactos.isEmpty()) {
                    System.out.println("La agenda está vacía.");
                } else {
                    for (Contacto c : contactos) {
                        System.out.println(c);
                        System.out.println("---------------------------------");
                    }
                }

            } else if (opcion == 3) {
                String texto = leerTextoNoVacio(sc, "Buscar por nombre/apellidos: ");
                List<Contacto> resultados = agenda.buscarPorNombre(texto);

                if (resultados.isEmpty()) {
                    System.out.println("No se encontraron contactos.");
                } else {
                    for (Contacto c : resultados) {
                        System.out.println(c);
                        System.out.println("---------------------------------");
                    }
                }

            } else if (opcion == 4) {
                int id = leerEntero(sc, "ID del contacto a borrar: ");
                boolean borrado = agenda.eliminarContactoPorId(id);
                if (borrado) {
                    System.out.println("Contacto borrado.");
                } else {
                    System.out.println("No existe un contacto con ese ID.");
                }

            } else if (opcion == 5) {
                int id = leerEntero(sc, "ID del contacto al que añadir teléfono: ");
                Contacto c = agenda.obtenerPorId(id);

                if (c == null) {
                    System.out.println("No existe un contacto con ese ID.");
                } else {
                    crearTelefono(sc,c);
                    System.out.println("Teléfono añadido.");
                }

            } else if (opcion == 0) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
        return opcion;
	}
}