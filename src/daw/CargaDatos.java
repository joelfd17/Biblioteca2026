package daw;

import java.time.LocalDate;

public class CargaDatos {

    public static void cargar() {

        Biblioteca2026.libros.add(new Libro("1-11", "El Hobbit", "JRR Tolkien", "Aventuras", 3));
        Biblioteca2026.libros.add(new Libro("1-22", "El Silmarillon", "JRR Tolkien", "Aventuras", 3));
        Biblioteca2026.libros.add(new Libro("1-33", "El Medico", "N. Gordon", "Aventuras", 4));
        Biblioteca2026.libros.add(new Libro("1-44", "Chaman", "N. Gordon", "Aventuras", 3));
        Biblioteca2026.libros.add(new Libro("1-55", "Momo", "M. Ende", "Aventuras", 2));
        Biblioteca2026.libros.add(new Libro("1-66", "Paraiso inhabitado", "A.M.Matute", "Aventuras", 2));
        Biblioteca2026.libros.add(new Libro("1-77", "Olvidado Rey Gudu", "A.M.Matute", "Aventuras", 0));
        Biblioteca2026.libros.add(new Libro("1-88", "El ultimo barco", "D.Villar", "Novela Negra", 3));
        Biblioteca2026.libros.add(new Libro("1-99", "Ojos de agua", "D.Villar", "Novela Negra", 0));

        Biblioteca2026.usuarios.add(new Usuario("11", "Ana", "ana@email.com", "621111111"));
        Biblioteca2026.usuarios.add(new Usuario("22", "David", "david@email.com", "622222222"));
        Biblioteca2026.usuarios.add(new Usuario("33", "Bea", "bea@email.com", "623333333"));
        Biblioteca2026.usuarios.add(new Usuario("44", "Lucas", "lucas@email.com", "624444444"));
        Biblioteca2026.usuarios.add(new Usuario("55", "Carlota", "carlota@email.com", "625555555"));
        Biblioteca2026.usuarios.add(new Usuario("66", "Juan", "juan@email.com", "626666666"));

        LocalDate hoy = LocalDate.now();

        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(0), Biblioteca2026.usuarios.get(0), hoy, hoy.plusDays(15)));
        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(1), Biblioteca2026.usuarios.get(0), hoy, hoy.plusDays(15)));
        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(5), Biblioteca2026.usuarios.get(0), hoy, hoy.plusDays(15)));
        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(0), Biblioteca2026.usuarios.get(4), hoy, hoy.plusDays(15)));
        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(0), Biblioteca2026.usuarios.get(1), hoy, hoy.plusDays(15)));

        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(5), Biblioteca2026.usuarios.get(1), hoy.minusDays(17), hoy.minusDays(2)));
        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(1), Biblioteca2026.usuarios.get(4), hoy.minusDays(18), hoy.minusDays(3)));
        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(2), Biblioteca2026.usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        Biblioteca2026.prestamos.add(new Prestamo(Biblioteca2026.libros.get(3), Biblioteca2026.usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));

        Biblioteca2026.prestamosHist.add(new Prestamo(Biblioteca2026.libros.get(0), Biblioteca2026.usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        Biblioteca2026.prestamosHist.add(new Prestamo(Biblioteca2026.libros.get(2), Biblioteca2026.usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        Biblioteca2026.prestamosHist.add(new Prestamo(Biblioteca2026.libros.get(7), Biblioteca2026.usuarios.get(4), hoy.minusDays(30), hoy.minusDays(15)));
        Biblioteca2026.prestamosHist.add(new Prestamo(Biblioteca2026.libros.get(5), Biblioteca2026.usuarios.get(4), hoy.minusDays(20), hoy.minusDays(15)));
        Biblioteca2026.prestamosHist.add(new Prestamo(Biblioteca2026.libros.get(1), Biblioteca2026.usuarios.get(1), hoy.minusDays(20), hoy.minusDays(5)));
        Biblioteca2026.prestamosHist.add(new Prestamo(Biblioteca2026.libros.get(7), Biblioteca2026.usuarios.get(2), hoy.minusDays(10), hoy));
        Biblioteca2026.prestamosHist.add(new Prestamo(Biblioteca2026.libros.get(6), Biblioteca2026.usuarios.get(3), hoy.minusDays(10), hoy));
    }
}
