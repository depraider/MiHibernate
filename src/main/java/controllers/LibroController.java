package controllers;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import models.Libro;

public class LibroController {
	public String createLibro(String titulo, String autor) {
		SessionFactory sessionFactory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Libro.class)
				.buildSessionFactory();
		Session session = sessionFactory.openSession();

		try {
			Libro libro = new Libro(titulo, autor);
			session.beginTransaction();
			session.persist(libro);
			session.getTransaction().commit();
			sessionFactory.close();

			return "Libro Creado";
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "Error al registrar libro";
	}

	public String deleteLibro(int id) {
		SessionFactory sessionFactory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Libro.class)
				.buildSessionFactory();
		Session session = sessionFactory.openSession();

		try {
			session.beginTransaction();
			Libro libro = session.find(Libro.class, id);
			session.remove(libro);
			session.getTransaction().commit();
			sessionFactory.close();
			return "Libro Eliminado Correctamente";
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "Error al eliminar libro";
	}

	public String updateLibro(int id, String titulo, String autor) {
		SessionFactory sessionFactory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Libro.class)
				.buildSessionFactory();
		Session session = sessionFactory.openSession();

		try {
			session.beginTransaction();
			Libro libro = session.find(Libro.class, id);
			libro.setTitulo(titulo);
			libro.setAutor(autor);
			session.merge(libro);
			session.getTransaction().commit();
			sessionFactory.close();
			return "Libro Actualizado Correctamente";
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "Error al actualizar libro";
	}

	public String getLibro(int id) {
		SessionFactory sessionFactory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Libro.class)
				.buildSessionFactory();
		Session session = sessionFactory.openSession();

		try {
			session.beginTransaction();
			Libro libro = session.find(Libro.class, id);
			session.getTransaction().commit();
			sessionFactory.close();
			return libro != null ? libro.toString() : "El libro no existe";
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "Error al obtener libro";
	}
}
