package controlador;

import modelo.GestionArchivos;
import modelo.Usuario;
import java.util.List;

public class GestorUsuarios {

    private GestionArchivos archivoMgr;

    public GestorUsuarios() {
        this.archivoMgr = new GestionArchivos();
    }

    // CREATE
    public boolean procesarNuevoRegistro(int codigo, String nombre, String email) {
        Usuario nuevo = new Usuario(codigo, nombre, email);
        return archivoMgr.agregar(nuevo);
    }

    // READ
    public List<Usuario> obtenerListado() {
        return archivoMgr.cargarUsuarios();
    }

    // UPDATE
    public boolean modificarRegistro(int codigo, String nuevoNombre, String nuevoEmail) {
        Usuario modificado = new Usuario(codigo, nuevoNombre, nuevoEmail);
        return archivoMgr.modificar(modificado);
    }

    // DELETE
    public boolean eliminarRegistro(int codigo) {
        return archivoMgr.borrar(codigo);
    }
}