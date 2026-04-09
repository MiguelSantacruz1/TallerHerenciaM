public class Main {
    public static void main(String[] args) {

        // Creamos los objetos con datos distintos
        Libro lib1 = new Libro(1024, 1954, "El Señor de los Anillos", 65000.0);
        Disco disc1 = new Disco(42.2f, "Thriller", 42000.0);
        Video vid1 = new Video(2.26f, Idioma.INGLES, "The Matrix", 28500.0);

        // Los metemos al arreglo de Publicacion (polimorfismo en acción)
        Publicacion[] inventario = { lib1, disc1, vid1 };

        System.out.println("--- Sistema de Gestion de Publicaciones ---");

        // Recorremos e imprimimos
        for (int i = 0; i < inventario.length; i++) {
            System.out.println(inventario[i].toString());
        }
    }
}