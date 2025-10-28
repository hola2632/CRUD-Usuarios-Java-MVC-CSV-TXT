package principal;

import controlador.GestorUsuarios;
import vista.InterfazConsola;

public class Ejecutable {

    public static void main(String[] args) {
        GestorUsuarios gestor = new GestorUsuarios();
        InterfazConsola interfaz = new InterfazConsola(gestor);
        interfaz.mostrarOpciones();
    }
}