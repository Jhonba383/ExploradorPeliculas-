import java.util.*;

class Pelicula {
    String titulo;
    String genero;
    String director;
    int anio;

    public Pelicula(String titulo, String genero, String director, int anio) {
        this.titulo = titulo;
        this.genero = genero;
        this.director = director;
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "Título: " + titulo +
                " | Género: " + genero +
                " | Director: " + director +
                " | Año: " + anio;
    }
}

public class ExploradorPeliculas {
    private static HashMap<String, Pelicula> tablaPeliculas = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n=== EXPLORADOR DE PELÍCULAS (HASHING) ===");
            System.out.println("1. Registrar película");
            System.out.println("2. Buscar película por título");
            System.out.println("3. Listar películas (orden alfabético)");
            System.out.println("4. Eliminar película");
            System.out.println("5. Mostrar Hash Table");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarPelicula();
                case 2 -> buscarPelicula();
                case 3 -> listarPeliculas();
                case 4 -> eliminarPelicula();
                case 5 -> mostrarTablaHash();
                case 6 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida, intenta nuevamente.");
            }

        } while (opcion != 6);
    }

    private static void registrarPelicula() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Género: ");
        String genero = sc.nextLine();
        System.out.print("Director: ");
        String director = sc.nextLine();
        System.out.print("Año: ");
        int anio = sc.nextInt();
        sc.nextLine();

        tablaPeliculas.put(titulo.toLowerCase(), new Pelicula(titulo, genero, director, anio));
        System.out.println("✅ Película registrada exitosamente!");
    }

    private static void buscarPelicula() {
        System.out.print("Ingrese el título a buscar: ");
        String titulo = sc.nextLine().toLowerCase();

        Pelicula p = tablaPeliculas.get(titulo);
        if (p != null) {
            System.out.println("\n🔎 Resultado encontrado:");
            System.out.println(p);
        } else {
            System.out.println("❌ Película NO encontrada.");
        }
    }

    private static void listarPeliculas() {
        if (tablaPeliculas.isEmpty()) {
            System.out.println("No hay películas registradas.");
            return;
        }

        System.out.println("\n📚 Lista de Películas:");
        tablaPeliculas.values().stream()
                .sorted(Comparator.comparing(p -> p.titulo.toLowerCase()))
                .forEach(System.out::println);
    }

    private static void eliminarPelicula() {
        System.out.print("Ingrese el título de la película a eliminar: ");
        String titulo = sc.nextLine().toLowerCase();
        if (tablaPeliculas.remove(titulo) != null) {
            System.out.println("✅ Película eliminada.");
        } else {
            System.out.println("❌ No se encontró la película.");
        }
    }

    private static void mostrarTablaHash() {
        System.out.println("\n🗂️ Contenido interno del Hash (para evidencia de estructura):");
        System.out.println(tablaPeliculas);
    }
}