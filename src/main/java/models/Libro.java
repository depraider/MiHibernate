package models;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  private String titulo;
  private String autor;

  public Libro() {
  }

  public Libro(String titulo, String autor) {
    this.titulo = titulo;
    this.autor = autor;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public String getAutor() {
    return autor;
  }

  public void setAutor(String autor) {
    this.autor = autor;
  }

  @Override
  public String toString() {
    return "Libro{id=" + id + ", titulo='" + titulo + "', autor='" + autor + "'}";
  }
}
