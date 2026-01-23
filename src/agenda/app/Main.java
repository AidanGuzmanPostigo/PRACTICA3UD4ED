package agenda.app;

import agenda.dominio.Agenda;

public class Main {

    public static void main(String[] args) {
    	Consola consola = new Consola();
    	Menu menu = new Menu(consola);
        Agenda agenda = new Agenda();
        GestorAgenda gestorAgenda = new GestorAgenda(consola, agenda);
        int opcion = -1;
        do {
        	menu.mostrar();
        	opcion = menu.leerOpcion();
        	if (opcion == 1) {
        		gestorAgenda.agregarContacto(consola, agenda);
        	} else if (opcion == 2) {
        		gestorAgenda.listarContactos();
        	} else if (opcion == 3) {
        		gestorAgenda.buscarContacto();
        	} else if (opcion == 4) {
        		gestorAgenda.borrarContacto();
        	} else if (opcion == 5) {
        		gestorAgenda.agregarTelefono();
        	}else if (opcion == 0) {
        		consola.escribirLinea("Saliendo...");
        	}
        }while(opcion!=0);
        consola.cerrar();
    }
}