
package cr.ac.ucenfotec.tl.Controlador;

import cr.ac.ucenfotec.bl.logica.Coleccion;
import cr.ac.ucenfotec.ui.interfazUsuario.Menu;

public class Controller {

    // Atributos
    private Menu menu;
    private Coleccion coleccion;

    // Constructor
    public Controller(Menu menu, Coleccion coleccion) {
        this.menu = menu;
        this.coleccion = coleccion;
    }

    // Procesar las opciones del menu principal
    public void procesarSeleccionPrincipal(int opcion) {

        switch (opcion) {

            case 1:
                menu.agregarFigura();
                break;

            case 2:
                menu.agregarCuerpo();
                break;

            case 3:
                coleccion.listarFiguras();
                break;

            case 4:
                coleccion.listarCuerpos();
                break;

            case 5:
                System.out.println("Area total: " +
                        coleccion.calcularAreaTotal());
                break;

            case 6:
                System.out.println("Perimetro total: " +
                        coleccion.calcularPerimetroTotal());
                break;

            case 7:
                System.out.println("Volumen total: " +
                        coleccion.calcularVolumenTotal());
                break;

            case 8:
                menu.modificarFigura();
                break;

            case 9:
                menu.modificarCuerpo();
                break;

            case 10:
                menu.eliminarFigura();
                break;

            case 11:
                menu.eliminarCuerpo();
                break;

            case 0:
                System.out.println("Programa finalizado");
                break;

            default:
                System.out.println("Opcion no valida");
                break;
        }
    }
}
