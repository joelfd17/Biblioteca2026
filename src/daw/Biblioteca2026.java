package daw;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca2026 {

    public static ArrayList<Libro> libros = new ArrayList<>();
    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static ArrayList<Prestamo> prestamos = new ArrayList<>();
    public static ArrayList<Prestamo> prestamosHist = new ArrayList<>();

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        CargaDatos.cargar();   // 🔗 CONEXIÓN ENTRE LOS DOS CÓDIGOS
        menu();
    }

    // ================= MENÚ =================
    public static void menu() {
        int opcion;
        do {
            System.out.println("""
                \n--- MENÚ BIBLIOTECA 2026 ---
                1. Consultar préstamos por ISBN
                2. Libros nunca prestados
                3. Usuarios con préstamos activos
                4. Usuarios con préstamos fuera de plazo
                5. Préstamos de noviembre
                0. Salir
                """);

            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> uno();
                case 2 -> dos();
                case 3 -> tres();
                case 4 -> cuatro();
                case 5 -> cinco();
                case 0 -> System.out.println("Adiós 👋");
                default -> System.out.println("Opción incorrecta");
            }
        } while (opcion != 0);
    }

    // ================= MÉTODOS DEL EJERCICIO =================

    public static void uno() {
        System.out.print("ISBN LIBRO para consultar prestamos: ");
        String isbn = sc.next();
        int pos = buscaIsbn(isbn);

        if (pos == -1) {
            System.out.println("Ese ISBN no existe en la biblioteca");
        } else {
            System.out.println("Prestamos activos del libro: " + libros.get(pos).getTitulo());
            int contador = 0;

            for (Prestamo p : prestamos) {
                if (p.getLibroPrest().equals(libros.get(pos))) {
                    System.out.println(p);
                    contador++;
                }
            }
            System.out.println("\nTiene " + contador + " prestamos activos");
        }
    }

    public static void dos() {
        System.out.println("\nLibros NUNCA prestados:\n");

        for (Libro l : libros) {
            boolean prestado = false;

            for (Prestamo p : prestamos) {
                if (p.getLibroPrest().equals(l)) {
                    prestado = true;
                    break;
                }
            }

            if (!prestado) {
                for (Prestamo p : prestamosHist) {
                    if (p.getLibroPrest().equals(l)) {
                        prestado = true;
                        break;
                    }
                }
            }

            if (!prestado) {
                System.out.println(l);
            }
        }
    }

    public static void tres() {
        System.out.println("Usuarios que tienen al menos 1 préstamo ACTIVO:\n");

        for (Usuario u : usuarios) {
            for (Prestamo p : prestamos) {
                if (p.getUsuarioPrest().equals(u)) {
                    System.out.println(u.getNombre());
                    break;
                }
            }
        }
    }

    public static void cuatro() {
        System.out.println("Usuarios que tienen PRÉSTAMOS FUERA DE PLAZO:\n");

        for (Usuario u : usuarios) {
            for (Prestamo p : prestamos) {
                if (p.getUsuarioPrest().equals(u)
                        && p.getFechaDev().isBefore(LocalDate.now())) {
                    System.out.println(u);
                    break;
                }
            }
        }
    }

    public static void cinco() {
        System.out.println("PRÉSTAMOS realizados en el mes de NOVIEMBRE:\n");

        for (Prestamo p : prestamos) {
            if (p.getFechaPrest().getMonthValue() == 11) {
                System.out.println(p);
            }
        }
        for (Prestamo p : prestamosHist) {
            if (p.getFechaPrest().getMonthValue() == 11) {
                System.out.println(p);
            }
        }
    }

    // ================= AUXILIAR =================
    public static int buscaIsbn(String isbn) {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getIsbn().equals(isbn)) {
                return i;
            }
        }
        return -1;
    }
}
// prueba git