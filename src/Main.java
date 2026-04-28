import dao.ActorDAO;
import dao.PeliculaDAO;
import modelo.Actor;
import modelo.Pelicula;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws SQLException {
    String url = "jdbc:mysql://localhost:3306/Cine";
    String user = "root";
    String password = "1234";
    Connection con = DriverManager.getConnection(url, user, password);

    Pelicula p = new Pelicula("Antes de amanecer", "Romance", 141, 25000000.00);
    PeliculaDAO peliculaDAO = new PeliculaDAO();
    peliculaDAO.insertarPelicula(p);
    System.out.println("Película insertada");

    p.setTitulo("Bob Esponja: un héroe fuera del agua");
    peliculaDAO.actualizarPelicula(p, p.getId());
    System.out.println("Película actualizada");

    peliculaDAO.borrarPelicula(p.getId());
    System.out.println("Pelicula borrada");

    System.out.println("Películas y actores: ");
    for (Map<String, Object> fila : peliculaDAO.getPeliculasYTotalActores()) {
        System.out.println(fila.get("titulo") + " " + fila.get("total_actores"));
    }
    System.out.println("Actores de la película 1: ");
    for (Actor a : peliculaDAO.getActoresSegunPelicula(1)) {
        System.out.println(a.getNombre());
    }
    System.out.println("Películas con más de 3 actores: ");
    for (Map<String, Object> fila : peliculaDAO.getPeliculasConMasDe3Actores()) {
        System.out.println(fila.get("titulo") + " " + fila.get("total_actores"));
    }
    System.out.println("Top 3 películas por presupuesto: ");
    for (Pelicula pelicula : peliculaDAO.getTop3PeliculasMayorPresupuesto()) {
        System.out.println(pelicula.getTitulo() + " " + pelicula.getPresupuesto());
    }

    System.out.println("Película más larga de Ciencia Ficción: ");
    Pelicula masLarga = peliculaDAO.getPeliculaMasLargaPorGenero("Ciencia Ficción");
    System.out.println(masLarga.getTitulo() + " " + masLarga.getDuracion() + " minutos");

    Actor a = new Actor();
    a.setNombre("David");
    a.setNacionalidad("Bulgaria");
    a.setEdad(18);

    int idActor = Actor.insertarActor(a);
    System.out.println("Actor insertado");

    a.setNombre("David Bisbal");
    ActorDAO.actualizarActor(a, idActor);
    System.out.println("Actor actualizado  correctamente"); // Todas las consultas anteriores se han procesado correctamente,
    // a partir de aqui me salta error.


}



