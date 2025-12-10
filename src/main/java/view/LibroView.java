package view;

import controllers.LibroController;

public class LibroView {

	public static void main(String[] args) {
		// Crear un libro
		String libroCreado = new LibroController().createLibro("Cien Años de Soledad", "Gabriel García Márquez");
		System.out.println(libroCreado);

		// Obtener un libro
		String libro = new LibroController().getLibro(1);
		System.out.println(libro);

		// Actualizar un libro
		String libroActualizado = new LibroController().updateLibro(1, "El amor en los tiempos del cólera", "Gabriel García Márquez");
		System.out.println(libroActualizado);

		// Eliminar un libro
		String libroEliminado = new LibroController().deleteLibro(1);
		System.out.println(libroEliminado);
	}

}
