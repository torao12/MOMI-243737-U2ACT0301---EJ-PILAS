package Historial_Navegacion;
import java.util.Stack;

class PaginaWeb {
    String url;

    // Constructor de la Página
    public PaginaWeb(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return url;
    }

    static class HistorialNavegador {
        // --- Nombres cambiados ---
        private Stack<PaginaWeb> historialAtras;
        private Stack<PaginaWeb> historialAdelante;
        private PaginaWeb paginaActual;

        public HistorialNavegador() {
            // --- Nombres cambiados ---
            historialAtras = new Stack<>();
            historialAdelante = new Stack<>();
            paginaActual = null; // Se empieza sin ver ninguna pagina
        }

        // --- Nombre de método cambiado ---
        public void visitarPagina(PaginaWeb nuevaPagina) {
            System.out.println("Estamos visitando: " + nuevaPagina);

            if (paginaActual != null) {
                // --- Nombre cambiado ---
                historialAtras.push(paginaActual);
            }

            // la nueva pagina es ahora la actual
            paginaActual = nuevaPagina;

            // Si visitamos una nueva, la pila de adelante se borra.
            // --- Nombre cambiado ---
            if (!historialAdelante.isEmpty()) {
                System.out.println(" --- Borrando historial 'adelante' --- ");
                // --- Nombre cambiado ---
                historialAdelante.clear();
            }
        }

        // --- Nombre de método cambiado ---
        public void irAtras() {
            // --- Nombre cambiado ---
            if (!historialAtras.isEmpty()) {
                System.out.println("<--- ATRAS: no hay mas páginas tilin");
                return;
            }

            // se guarda la actual en la de adelante
            // --- Nombre cambiado ---
            historialAdelante.push(paginaActual);

            // sacamos la de atras y se muestra
            // --- Nombre cambiado ---
            paginaActual = historialAtras.pop();

            System.out.println("<--- Atras: cargando " + paginaActual);
        }

        // --- Nombre de método cambiado ---
        public void irAdelante() {
            // --- Nombre cambiado ---
            if (historialAdelante.isEmpty()){
                System.out.println("---> Adelante: No hay más paginas tilin");
                return;
            }

            // Se guarda la pagina actual en la pila Atras
            // --- Nombre cambiado ---
            historialAtras.push(paginaActual);

            // Se muestra la pila de adelante
            // --- Nombre cambiado ---
            paginaActual = historialAdelante.pop();

            System.out.println("---> Adelante: cargando " + paginaActual);
        }

        // --- Nombre de método cambiado ---
        public void mostrarEstado(){
            System.out.println("\n ---  Estado del Navegador  ---- ");
            // --- Nombres cambiados ---
            System.out.println("Historial Atrás: " + historialAtras);
            System.out.println("Página Actual: " + paginaActual);
            System.out.println("Historial Adelante: " + historialAdelante);
            System.out.println("---------------------------------");
        }
    }
}