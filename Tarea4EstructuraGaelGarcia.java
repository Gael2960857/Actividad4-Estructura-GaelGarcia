package tarea4estructuragaelgarcia;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Tarea4EstructuraGaelGarcia {
    // Instancia del árbol usando Empleado
    private static ArbolBinario arbolEmpleados = new ArbolBinario();
    
    // Usaremos BufferedReader para reemplazar a java.util.Scanner
    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        @SuppressWarnings("UnusedAssignment")
        int opcion = -1; // Inicializamos con un valor que no sea 5

        System.out.println("--- Sistema de Gestión de Empleados con Árbol Binario ---");
        
        cargarEmpleadosIniciales();

        do {
            try {
                mostrarMenu();
                opcion = leerOpcion();

                switch (opcion) {
                    case 1 -> insertarEmpleado();
                    case 2 -> buscarEmpleado();
                    case 3 -> eliminarEmpleado();
                    case 4 -> recorridos();
                    case 5 -> System.out.println("Saliendo del sistema. ¡Adiós!");
                    default -> System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (IOException e) {
                System.out.println("❌ ERROR de entrada/salida: " + e.getMessage());
                opcion = -1; // Para que el ciclo continúe
            }
            System.out.println("---------------------------------------------------------");

        } while (opcion != 5);
        
        try {
            reader.close();
        } catch (IOException e) {
        }
    }

    // --- Lógica del Menú y Lectura ---

    private static void mostrarMenu() {
        System.out.println("Gael Andrés García García AL02960857");
        System.out.println("\nSeleccione una operación:");
        System.out.println("1. Insertar nuevo empleado");
        System.out.println("2. Buscar empleado por ID");
        System.out.println("3. Eliminar empleado por ID");
        System.out.println("4. Mostrar recorridos (Inorden, Preorden, Postorden)");
        System.out.println("5. Salir");
        System.out.print("Opción: ");
    }
    
    // Este método ahora lanza una IOException que es manejada en el main
    private static int leerOpcion() throws IOException {
        String linea = reader.readLine();
        try {
            return Integer.parseInt(linea);
        } catch (NumberFormatException e) {
            return -1; // Valor no válido
        }
    }

    // --- Métodos de Operación Modificados para manejar IOException ---

    private static void cargarEmpleadosIniciales() {        
        arbolEmpleados.insertar(50, "Ana Pérez");
        arbolEmpleados.insertar(30, "Luis Gómez");
        arbolEmpleados.insertar(70, "Marta Díaz");
        arbolEmpleados.insertar(20, "Carlos Ruiz");
        arbolEmpleados.insertar(40, "Elena Soto");
        arbolEmpleados.insertar(85, "Sofía Torres");
        arbolEmpleados.insertar(45, "Javier Montes");
    }
    
    private static void insertarEmpleado() throws IOException {
        try {
            System.out.print("Ingrese ID del empleado (entero): ");
            int id = Integer.parseInt(reader.readLine());
            
            System.out.print("Ingrese Nombre del empleado: ");
            String nombre = reader.readLine();
            
            arbolEmpleados.insertar(id, nombre);
            System.out.println("✅ Empleado " + id + "-" + nombre + " insertado.");
            
        } catch (NumberFormatException e) {
            System.out.println("❌ ERROR: El ID debe ser un número entero.");
        }
    }

    private static void buscarEmpleado() throws IOException {
        try {
            System.out.print("Ingrese ID del empleado a buscar: ");
            int id = Integer.parseInt(reader.readLine());
            
            if (arbolEmpleados.buscar(id)) {
                System.out.println("✅ El empleado con ID " + id + " es: " + arbolEmpleados.getnombre(id));
            } else {
                System.out.println("❌ Empleado con ID " + id + " NO encontrado.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ ERROR: El ID debe ser un número entero.");
        }
    }
    
    private static void eliminarEmpleado() throws IOException {
        try {
            System.out.print("Ingrese ID del empleado a eliminar: ");
            int id = Integer.parseInt(reader.readLine());
            
            if (arbolEmpleados.buscar(id)) {
                arbolEmpleados.eliminar(id);
                System.out.println("✅ Empleado con ID " + id + " ha sido eliminado.");
                System.out.print("Estado del árbol (Inorden): ");
                arbolEmpleados.recorrerInorden();
            } else {
                System.out.println("❌ Empleado con ID " + id + " NO encontrado para eliminar.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ ERROR: El ID debe ser un número entero.");
        }
    }
    
    private static void recorridos() throws IOException {
        @SuppressWarnings("UnusedAssignment")
        int opcionRecorrido = -1;

        do {
            mostrarSubMenuRecorridos();
            try {
                opcionRecorrido = Integer.parseInt(reader.readLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Opción no válida. Por favor, ingrese un número.");
                opcionRecorrido = -1;
                continue; // Volver al inicio del ciclo
            }

            System.out.println("--- Resultado del Recorrido ---");
            switch (opcionRecorrido) {
                case 1 -> arbolEmpleados.recorrerInorden();
                case 2 -> arbolEmpleados.recorrerPreorden();
                case 3 -> arbolEmpleados.recorrerPostorden();
                case 4 -> System.out.println("Volviendo al menú principal.");
                default -> System.out.println("Opción de recorrido no válida. Intente de nuevo.");
            }
            System.out.println("-----------------------------------");
        } while (opcionRecorrido != 4);
    }

    private static void mostrarSubMenuRecorridos() {
        System.out.println("\n--- Seleccione el Tipo de Recorrido ---");
        System.out.println("1. Recorrido Inorden (ID's Ordenados)");
        System.out.println("2. Recorrido Preorden (Raíz -> Izq -> Der)");
        System.out.println("3. Recorrido Postorden (Izq -> Der -> Raíz)");
        System.out.println("4. Volver al Menú Principal");
        System.out.print("Opción: ");
    }
}
