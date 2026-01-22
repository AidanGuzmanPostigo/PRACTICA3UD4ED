package agenda.app;

import java.util.List;

public class Menu {
	private Consola consola;
	public Menu(Consola consola) {
		this.consola = consola;
	}
	public void mostrar() {
		System.out.println("\n====== AGENDA (Consola) ======");
        System.out.println("1) Añadir contacto");
        System.out.println("2) Listar contactos");
        System.out.println("3) Buscar contacto");
        System.out.println("4) Borrar contacto por ID");
        System.out.println("5) Añadir teléfono a contacto");
        System.out.println("0) Salir");
        System.out.println("==============================");
	}
	public int leerOpcion() {
		int opcion = -1;

        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Opción: ");

            if (opcion == 1) {
                Contacto nuevo = crearContacto(sc, agenda.getSiguienteId(), agenda);
                System.out.println("Contacto añadido con ID " + nuevo.getId());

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



//TODO: Crear la clase Menu completa, con la documentación 
//(fijaros en la clase Consola, en el UML y en el código que ya tenéis y estamos refactorizando).