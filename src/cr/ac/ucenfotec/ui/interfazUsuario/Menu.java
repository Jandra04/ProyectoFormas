
package cr.ac.ucenfotec.ui.interfazUsuario;

import cr.ac.ucenfotec.bl.entities.*;
import cr.ac.ucenfotec.bl.logica.Coleccion;
import cr.ac.ucenfotec.bl.exceptions.FormaNoEncontradaException;
import cr.ac.ucenfotec.bl.exceptions.OpcionInvalidaException;
import cr.ac.ucenfotec.tl.Controlador.Controller;

import java.util.Scanner;

public class Menu {

    // Atributos
    private Scanner entrada;
    private Coleccion coleccion;
    private Controller controller;

    // Constructor
    public Menu() {
        entrada = new Scanner(System.in);
        coleccion = new Coleccion();
        controller = new Controller(this, coleccion);
    }

    // Menu principal
    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- Menu principal ---");
            System.out.println("1) Agregar figura");
            System.out.println("2) Agregar cuerpo");
            System.out.println("3) Listar figuras");
            System.out.println("4) Listar cuerpos");
            System.out.println("5) Calcular area total");
            System.out.println("6) Calcular perimetro total");
            System.out.println("7) Calcular volumen total");
            System.out.println("8) Modificar figura");
            System.out.println("9) Modificar cuerpo");
            System.out.println("10) Eliminar figura");
            System.out.println("11) Eliminar cuerpo");
            System.out.println("0) Salir");

            opcion = leerEntero("Seleccione una opcion: ");

            try {
                validarOpcion(opcion);
                controller.procesarSeleccionPrincipal(opcion);

            } catch (OpcionInvalidaException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    // Validar opcion del menu
    private void validarOpcion(int opcion)
            throws OpcionInvalidaException {

        if (opcion < 0 || opcion > 11) {
            throw new OpcionInvalidaException(
                    "La opcion seleccionada no existe");
        }
    }

    // Agregar figura
    public void agregarFigura() {
        Figura figura = crearFigura();

        if (figura != null) {
            coleccion.agregarFigura(figura);
            System.out.println("Figura agregada correctamente");
        }
    }

    // Crear figura
    private Figura crearFigura() {
        System.out.println("\n--- Agregar figura ---");
        System.out.println("1) Circulo");
        System.out.println("2) Rectangulo");
        System.out.println("3) Cuadrado");
        System.out.println("4) Rombo");
        System.out.println("5) Triangulo");

        int opcion = leerEntero("Seleccione una figura: ");

        switch (opcion) {
            case 1:
                return new Circulo(leerPositivo("Radio: "));

            case 2:
                return new Rectangulo(
                        leerPositivo("Base: "),
                        leerPositivo("Altura: "));

            case 3:
                return new Cuadrado(leerPositivo("Lado: "));

            case 4:
                return crearRombo();

            case 5:
                double lado1 = leerPositivo("Lado 1: ");
                double lado2 = leerPositivo("Lado 2: ");
                double lado3 = leerPositivo("Lado 3: ");

                return crearTriangulo(lado1, lado2, lado3);

            default:
                throw new IllegalArgumentException(
                        "Tipo de figura no valido");
        }
    }

    // Crear rombo
    private Rombo crearRombo() {
        double mayor = leerPositivo("Diagonal mayor: ");
        double menor = leerPositivo("Diagonal menor: ");

        if (menor > mayor) {
            throw new IllegalArgumentException(
                    "La diagonal menor no puede ser mayor");
        }

        return new Rombo(mayor, menor);
    }

    // Determinar el tipo de triangulo
    private Figura crearTriangulo(double lado1, double lado2,
                                  double lado3) {

        if (lado1 == lado2 && lado2 == lado3) {
            return new Equilatero(lado1);
        }

        if (lado1 == lado2) {
            return new Isosceles(lado1, lado3);
        }

        if (lado1 == lado3) {
            return new Isosceles(lado1, lado2);
        }

        if (lado2 == lado3) {
            return new Isosceles(lado2, lado1);
        }

        return new Escaleno(lado1, lado2, lado3);
    }

    // Agregar cuerpo
    public void agregarCuerpo() {
        Cuerpo cuerpo = crearCuerpo();

        if (cuerpo != null) {
            coleccion.agregarCuerpo(cuerpo);
            System.out.println("Cuerpo agregado correctamente");
        }
    }

    // Crear cuerpo
    private Cuerpo crearCuerpo() {
        System.out.println("\n--- Agregar cuerpo ---");
        System.out.println("1) Cubo");
        System.out.println("2) Cilindro");
        System.out.println("3) Tetraedro");
        System.out.println("4) Esfera");

        int opcion = leerEntero("Seleccione un cuerpo: ");

        switch (opcion) {
            case 1:
                return new Cubo(
                        new Cuadrado(leerPositivo("Lado: ")));

            case 2:
                double radio = leerPositivo("Radio: ");
                double altura = leerPositivo("Altura: ");

                return new Cilindro(new Circulo(radio), altura);

            case 3:
                return new Tetraedro(
                        new Equilatero(leerPositivo("Lado: ")));

            case 4:
                return new Esfera(leerPositivo("Radio: "));

            default:
                throw new IllegalArgumentException(
                        "Tipo de cuerpo no valido");
        }
    }

    // Modificar figura
    public void modificarFigura() {
        int numero = seleccionarFigura();

        if (numero == -1) {
            return;
        }

        try {
            Figura actual = coleccion.buscarFigura(numero);
            Figura nueva = crearFiguraMismoTipo(actual);

            coleccion.modificarFigura(numero, nueva);

            System.out.println("Figura modificada correctamente");

        } catch (FormaNoEncontradaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Crear figura con nuevas medidas
    private Figura crearFiguraMismoTipo(Figura actual) {
        System.out.println("\nIngrese las nuevas medidas");

        if (actual instanceof Cuadrado) {
            return new Cuadrado(leerPositivo("Lado: "));
        }

        if (actual instanceof Rectangulo) {
            return new Rectangulo(
                    leerPositivo("Base: "),
                    leerPositivo("Altura: "));
        }

        if (actual instanceof Circulo) {
            return new Circulo(leerPositivo("Radio: "));
        }

        if (actual instanceof Rombo) {
            return crearRombo();
        }

        if (actual instanceof Equilatero) {
            return new Equilatero(leerPositivo("Lado: "));
        }

        if (actual instanceof Isosceles) {
            double igual = leerPositivo("Lado igual: ");
            double base = leerPositivo("Base: ");

            return new Isosceles(igual, base);
        }

        if (actual instanceof Escaleno) {
            double lado1 = leerPositivo("Lado 1: ");
            double lado2 = leerPositivo("Lado 2: ");
            double lado3 = leerPositivo("Lado 3: ");

            return new Escaleno(lado1, lado2, lado3);
        }

        throw new IllegalArgumentException(
                "Tipo de figura no valido");
    }

    // Modificar cuerpo
    public void modificarCuerpo() {
        int numero = seleccionarCuerpo();

        if (numero == -1) {
            return;
        }

        try {
            Cuerpo actual = coleccion.buscarCuerpo(numero);
            Cuerpo nuevo = crearCuerpoMismoTipo(actual);

            coleccion.modificarCuerpo(numero, nuevo);

            System.out.println("Cuerpo modificado correctamente");

        } catch (FormaNoEncontradaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Crear cuerpo con nuevas medidas
    private Cuerpo crearCuerpoMismoTipo(Cuerpo actual) {
        System.out.println("\nIngrese las nuevas medidas");

        if (actual instanceof Cubo) {
            return new Cubo(
                    new Cuadrado(leerPositivo("Lado: ")));
        }

        if (actual instanceof Cilindro) {
            double radio = leerPositivo("Radio: ");
            double altura = leerPositivo("Altura: ");

            return new Cilindro(new Circulo(radio), altura);
        }

        if (actual instanceof Tetraedro) {
            return new Tetraedro(
                    new Equilatero(leerPositivo("Lado: ")));
        }

        if (actual instanceof Esfera) {
            return new Esfera(leerPositivo("Radio: "));
        }

        throw new IllegalArgumentException(
                "Tipo de cuerpo no valido");
    }

    // Eliminar figura
    public void eliminarFigura() {
        int numero = seleccionarFigura();

        if (numero == -1) {
            return;
        }

        try {
            coleccion.eliminarFigura(numero);
            System.out.println("Figura eliminada correctamente");

        } catch (FormaNoEncontradaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Eliminar cuerpo
    public void eliminarCuerpo() {
        int numero = seleccionarCuerpo();

        if (numero == -1) {
            return;
        }

        try {
            coleccion.eliminarCuerpo(numero);
            System.out.println("Cuerpo eliminado correctamente");

        } catch (FormaNoEncontradaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Seleccionar figura
    private int seleccionarFigura() {
        if (coleccion.getFiguras().isEmpty()) {
            System.out.println("No hay figuras registradas");
            return -1;
        }

        coleccion.listarFiguras();

        return leerEntero("Numero de figura: ");
    }

    // Seleccionar cuerpo
    private int seleccionarCuerpo() {
        if (coleccion.getCuerpos().isEmpty()) {
            System.out.println("No hay cuerpos registrados");
            return -1;
        }

        coleccion.listarCuerpos();

        return leerEntero("Numero de cuerpo: ");
    }

    // Leer numeros enteros
    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            try {
                return Integer.parseInt(entrada.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero");
            }
        }
    }

    // Leer medidas positivas
    private double leerPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            try {
                double numero = Double.parseDouble(
                        entrada.nextLine().trim());

                if (Double.isFinite(numero) && numero > 0) {
                    return numero;
                }

            } catch (NumberFormatException e) {
                // Mostrar mensaje de error
            }

            System.out.println(
                    "Ingrese un numero mayor que cero");
        }
    }

    // Getter
    public Coleccion getColeccion() {
        return coleccion;
    }

    // Convertir a texto
    @Override
    public String toString() {
        return "Menu del proyecto de formas";
    }
}
