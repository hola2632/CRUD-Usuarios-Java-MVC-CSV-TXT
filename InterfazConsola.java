package vista;

import controlador.GestorUsuarios;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class InterfazConsola {
    private GestorUsuarios gestor;
    private Scanner entrada;

    public InterfazConsola(GestorUsuarios g) {
        this.gestor = g;
        this.entrada = new Scanner(System.in);
    }

    public void mostrarOpciones() {
        int opcion = -1;
        do {
            System.out.println("\n*** SISTEMA DE GESTIÓN DE USUARIOS ***");
            System.out.println("1. Registrar Nuevo Usuario");
            System.out.println("2. Consultar Listado");
            System.out.println("3. Editar Usuario");
            System.out.println("4. Remover Usuario");
            System.out.println("0. Finalizar");
            System.out.print("Ingrese su elección: ");

            try {
                opcion = entrada.nextInt();
                entrada.nextLine();

                switch (opcion) {
                    case 1: registrarUsuario(); break;
                    case 2: consultarUsuarios(); break;
                    case 3: editarUsuario(); break;
                    case 4: removerUsuario(); break;
                    case 0: System.out.println("Aplicación finalizada. Datos guardados en 'datos_usuarios.txt'."); break;
                    default: System.out.println("Opción inválida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: La entrada debe ser un número.");
                entrada.nextLine();
                opcion = -1;
            }
        } while (opcion != 0);
        entrada.close();
    }

    private void registrarUsuario() {
        System.out.print("Ingrese CÓDIGO (entero): ");
        int codigo = entrada.nextInt(); entrada.nextLine();
        System.out.print("Ingrese Nombre Completo: ");
        String nombre = entrada.nextLine();
        System.out.print("Ingrese Correo Electrónico: ");
        String email = entrada.nextLine();

        if (gestor.procesarNuevoRegistro(codigo, nombre, email)) {
            System.out.println("✅ Registro exitoso.");
        } else {
            System.out.println("❌ ERROR: El CÓDIGO " + codigo + " ya existe.");
        }
    }

    private void consultarUsuarios() {
        List lista = gestor.obtenerListado();
        if (lista.isEmpty()) {
            System.out.println("⚠️ No hay registros de usuarios.");
            return;
        }
        System.out.println("\n--- LISTADO DE USUARIOS ---");
        lista.forEach(System.out::println);
    }

    private void editarUsuario() {
        System.out.print("CÓDIGO del usuario a editar: ");
        int codigo = entrada.nextInt(); entrada.nextLine();
        System.out.print("Nuevo Nombre Completo: ");
        String nombre = entrada.nextLine();
        System.out.print("Nuevo Correo Electrónico: ");
        String email = entrada.nextLine();

        if (gestor.modificarRegistro(codigo, nombre, email)) {
            System.out.println("✅ Usuario " + codigo + " modificado.");
        } else {
            System.out.println("❌ Error: Código " + codigo + " no encontrado.");
        }
    }

    private void removerUsuario() {
        System.out.print("CÓDIGO del usuario a remover: ");
        int codigo = entrada.nextInt(); entrada.nextLine();

        if (gestor.eliminarRegistro(codigo)) {
            System.out.println("🗑️ Usuario " + codigo + " removido.");
        } else {
            System.out.println("❌ Error: Código " + codigo + " no encontrado.");
        }
    }
}