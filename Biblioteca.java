import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

class Libro {
    String titulo;
    String autor;
    int codigo;
    boolean disponible;

    public Libro(String titulo, String autor, int codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponible = true;
    }

    public void mostrarDatos() {
        System.out.println("Título: " + titulo + " | Autor: " + autor + " | Código: " + codigo + " | Disponible: " + disponible);
    }
}

class Usuario {
    
    String nombre;
    int idUsuario;
    int librosPrestados;

    public Usuario(String nombre, int idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
        this.librosPrestados = 0;
    }

    public void mostrarDatos() {
        System.out.println("Usuario: " + nombre + " | ID: " + idUsuario + " | Libros prestados: " + librosPrestados);
    }
}

public class Biblioteca {
    ArrayList<Libro> libros = new ArrayList<>();
    ArrayList<Usuario> usuarios = new ArrayList<>();
    ArrayList<String> historial = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void registrarLibro() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Código: ");
        int codigo = sc.nextInt();
        sc.nextLine();
        libros.add(new Libro(titulo, autor, codigo));
        System.out.println("Libro registrado.");
    }

    public void registrarUsuario() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        usuarios.add(new Usuario(nombre, id));
        System.out.println("Usuario registrado.");
    }

    public void prestarLibro() {
        System.out.print("ID Usuario: ");
        int id = sc.nextInt();
        System.out.print("Código Libro: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        Usuario u = buscarUsuario(id);
        Libro l = buscarLibro(codigo);

        if (u != null && l != null) {
            if (l.disponible && u.librosPrestados < 3) {
                l.disponible = false;
                u.librosPrestados++;
                LocalDate inicio = LocalDate.now();
                LocalDate limite = inicio.plusDays(7);
                historial.add("Préstamo -> Usuario: " + u.nombre + " | Libro: " + l.titulo + " | Fecha límite: " + limite);
                System.out.println("Préstamo realizado. Fecha límite: " + limite);
            } else {
                System.out.println("No se puede prestar (usuario con 3 libros o libro no disponible).");
            }
        } else {
            System.out.println("Usuario o libro no encontrado.");
        }
    }

    public void devolverLibro() {
        System.out.print("ID Usuario: ");
        int id = sc.nextInt();
        System.out.print("Código Libro: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        Usuario u = buscarUsuario(id);
        Libro l = buscarLibro(codigo);

        if (u != null && l != null && !l.disponible) {
            l.disponible = true;
            u.librosPrestados--;
            LocalDate hoy = LocalDate.now();
            LocalDate limite = hoy.minusDays(2); // 🔹 Simulación: el libro debía devolverse hace 2 días
            if (hoy.isAfter(limite)) {
                long diasRetraso = java.time.temporal.ChronoUnit.DAYS.between(limite, hoy);
                long multa = diasRetraso * 500;
                historial.add("Devolución con multa -> Usuario: " + u.nombre + " | Libro: " + l.titulo + " | Multa: $" + multa);
                System.out.println("Libro devuelto con retraso. Multa: $" + multa);
            } else {
                historial.add("Devolución a tiempo -> Usuario: " + u.nombre + " | Libro: " + l.titulo);
                System.out.println("Libro devuelto a tiempo.");
            }
        } else {
            System.out.println("No se puede devolver el libro.");
        }
    }

    public void mostrarLibrosDisponibles() {
        System.out.println("Libros disponibles:");
        for (Libro l : libros) {
            if (l.disponible) l.mostrarDatos();
        }
    }

    public void mostrarUsuarios() {
        System.out.println("Usuarios registrados:");
        for (Usuario u : usuarios) {
            u.mostrarDatos();
        }
    }

    public void mostrarHistorial() {
        System.out.println("Historial de préstamos y devoluciones:");
        for (String h : historial) {
            System.out.println(h);
        }
    }

    private Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.idUsuario == id) return u;
        }
        return null;
    }

    private Libro buscarLibro(int codigo) {
        for (Libro l : libros) {
            if (l.codigo == codigo) return l;
        }
        return null;
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Menú Biblioteca ---");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Mostrar libros disponibles");
            System.out.println("6. Mostrar usuarios");
            System.out.println("7. Mostrar historial");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1: b.registrarLibro(); break;
                case 2: b.registrarUsuario(); break;
                case 3: b.prestarLibro(); break;
                case 4: b.devolverLibro(); break;
                case 5: b.mostrarLibrosDisponibles(); break;
                case 6: b.mostrarUsuarios(); break;
                case 7: b.mostrarHistorial(); break;
            }
        } while (opcion != 0);

        System.out.println("Saliendo del sistema...");
        sc.close();
    }
}