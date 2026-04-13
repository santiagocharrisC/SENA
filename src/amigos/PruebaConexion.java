package amigos;

import java.util.Scanner;

public class PruebaConexion {
    public static void main(String[] args) {
        AmigoDAO dao = new AmigoDAO();
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n===== MENÚ CRUD =====");
            System.out.println("1. Insertar amigo");
            System.out.println("2. Ver todos los amigos");
            System.out.println("3. Actualizar amigo");
            System.out.println("4. Eliminar amigo");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = scanner.nextLine();
                    dao.insertar(nombre, telefono);
                    break;
                case 2:
                    dao.consultarTodos();
                    break;
                case 3:
                    System.out.print("ID del amigo a actualizar: ");
                    int idUp = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();
                    System.out.print("Nuevo teléfono: ");
                    String nuevoTelefono = scanner.nextLine();
                    dao.actualizar(idUp, nuevoNombre, nuevoTelefono);
                    break;
                case 4:
                    System.out.print("ID del amigo a eliminar: ");
                    int idDel = scanner.nextInt();
                    dao.eliminar(idDel);
                    break;
                case 5:
                    System.out.println("👋 ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 5);
        
        scanner.close();
    }
}