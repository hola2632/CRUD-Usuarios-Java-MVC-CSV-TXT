package modelo;

public class Usuario {

    private int codigo;
    private String nombreCompleto;
    private String email;

    public Usuario(int cod, String nombre, String correo) {
        this.codigo = cod;
        this.nombreCompleto = nombre;
        this.email = correo;
    }

    public int obtenerCodigo() { return codigo; }
    public String obtenerNombre() { return nombreCompleto; }
    public String obtenerEmail() { return email; }

    public void establecerNombre(String nuevoNombre) { this.nombreCompleto = nuevoNombre; }
    public void establecerEmail(String nuevoCorreo) { this.email = nuevoCorreo; }

    /** * Método auxiliar para formato de archivo de texto (CSV)
     */
    public String aFormatoArchivo() {
        return codigo + "," + nombreCompleto + "," + email;
    }

    @Override
    public String toString() {
        return "Código: " + codigo + ", Nombre: " + nombreCompleto + ", Email: " + email;
    }
}