package Gestor_Deshacer;

public class TestEditor {

    public static void main(String[] args) {
        EditorDeTexto editor = new EditorDeTexto();

        // Escribimos "Hola" posicion 0
        // --- 'cmdHola' cambiado a 'comandoHola' ---
        IComando comandoHola = new ComandoInsertar(editor.documento, "Hola", 0);
        editor.ejecutarAccion(comandoHola);

        // Escribimos " Mundo" posicion 4
        // --- 'cmdMundo' cambiado a 'comandoMundo' ---
        IComando comandoMundo = new ComandoInsertar(editor.documento, " Mundo", 4);
        editor.ejecutarAccion(comandoMundo);

        editor.mostrarDocumento(); // Muestra "Hola Mundo"

        // Deshacer
        editor.deshacer(); // Deshace " Mundo"
        editor.mostrarDocumento(); // Muestra "Hola"

        // Rehacer
        editor.rehacer(); // Rehace " Mundo"
        editor.mostrarDocumento(); // Muestra "Hola Mundo"


        // Deshacemos 2 veces
        editor.deshacer();
        editor.deshacer();
        editor.mostrarDocumento();

        // Realizamon una nueva accion
        // --- 'cmdAdios' cambiado a 'comandoAdios' ---
        IComando comandoAdios = new ComandoInsertar(editor.documento, "Adios", 0);
        editor.ejecutarAccion(comandoAdios);

        editor.mostrarDocumento(); // Muestra "Adios"


        // Intentamos rehacer
        editor.rehacer();

        editor.mostrarDocumento();
    }
}