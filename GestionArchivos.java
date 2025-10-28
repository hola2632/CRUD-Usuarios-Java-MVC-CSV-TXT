package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestionArchivos {

    private static final String RUTA_DATOS = "datos_usuarios.txt";
    private static final String SEPARADOR = ",";

    /**
     * Carga todos los usuarios desde el archivo de texto.
     */
    public List<Usuario> cargarUsuarios() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        File archivo = new File(RUTA_DATOS);

        if (!archivo.exists()) {
            return listaUsuarios;
        }

        try (Scanner scanner = new Scanner(archivo)) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                if (linea.isEmpty()) continue;

                String[] partes = linea.split(SEPARADOR);
                if (partes.length == 3) {
                    try {
                        int cod = Integer.parseInt(partes[0].trim());
                        String nom = partes[1].trim();
                        String mail = partes[2].trim();
                        listaUsuarios.add(new Usuario(cod, nom, mail));
                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato numérico en el archivo: " + partes[0]);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Archivo no encontrado: " + e.getMessage());
        }
        return listaUsuarios;
    }

    /**
     * Sobrescribe el archivo con la lista completa.
     */
    private void guardarLista(List<Usuario> usuarios) {
        try (PrintWriter escritor = new PrintWriter(new FileWriter(RUTA_DATOS))) {
            for (Usuario u : usuarios) {
                escritor.println(u.aFormatoArchivo());
            }
        } catch (IOException e) {
            System.err.println("Error de I/O al escribir: " + e.getMessage());
        }
    }

    /**
     * Verifica si el código ya existe.
     */
    public boolean validarCodigoExistente(int codigo) {
        return cargarUsuarios().stream().anyMatch(u -> u.obtenerCodigo() == codigo);
    }

    /**
     * CREATE: Añade un nuevo usuario. Retorna true si es exitoso.
     */
    public boolean agregar(Usuario nuevo) {
        if (validarCodigoExistente(nuevo.obtenerCodigo())) {
            return false;
        }
        List<Usuario> lista = cargarUsuarios();
        lista.add(nuevo);
        guardarLista(lista);
        return true;
    }

    /**
     * UPDATE: Modifica datos de un usuario por código.
     */
    public boolean modificar(Usuario modificado) {
        List<Usuario> lista = cargarUsuarios();
        boolean encontrado = false;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).obtenerCodigo() == modificado.obtenerCodigo()) {
                lista.set(i, modificado);
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            guardarLista(lista);
        }
        return encontrado;
    }

    /**
     * DELETE: Remueve un usuario por código.
     */
    public boolean borrar(int codigoUsuario) {
        List<Usuario> lista = cargarUsuarios();
        boolean removido = lista.removeIf(u -> u.obtenerCodigo() == codigoUsuario);

        if (removido) {
            guardarLista(lista);
        }
        return removido;
    }
}