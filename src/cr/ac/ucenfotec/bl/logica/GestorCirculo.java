
package cr.ac.ucenfotec.bl.logica;

import cr.ac.ucenfotec.bl.entities.Circulo;
import cr.ac.ucenfotec.bl.exceptions.FormaNoEncontradaException;
import cr.ac.ucenfotec.bl.exceptions.MedidaInvalidaException;
import cr.ac.ucenfotec.dl.daos.DAOCirculo;

import java.sql.SQLException;
import java.util.List;

public class GestorCirculo {

    // Atributos
    private DAOCirculo daoCirculo;

    // Constructor
    public GestorCirculo() {
        daoCirculo = new DAOCirculo();
    }

    // Agregar circulo
    public int agregarCirculo(double radio)
            throws MedidaInvalidaException, SQLException {

        validarRadio(radio);

        Circulo circulo = new Circulo(radio);

        return daoCirculo.insertar(circulo);
    }

    // Listar circulos
    public List<Circulo> listarCirculos() throws SQLException {

        return daoCirculo.listar();
    }

    // Buscar circulo
    public Circulo buscarCirculo(int id)
            throws FormaNoEncontradaException, SQLException {

        validarId(id);

        Circulo circulo = daoCirculo.buscarPorId(id);

        if (circulo == null) {
            throw new FormaNoEncontradaException(
                    "No se encontro el circulo seleccionado");
        }

        return circulo;
    }

    // Modificar circulo
    public void modificarCirculo(int id, double radio)
            throws MedidaInvalidaException,
            FormaNoEncontradaException,
            SQLException {

        validarId(id);
        validarRadio(radio);

        Circulo circulo = new Circulo(radio);

        boolean actualizado = daoCirculo.actualizar(id, circulo);

        if (!actualizado) {
            throw new FormaNoEncontradaException(
                    "No se encontro el circulo para modificar");
        }
    }

    // Eliminar circulo
    public void eliminarCirculo(int id)
            throws FormaNoEncontradaException, SQLException {

        validarId(id);

        boolean eliminado = daoCirculo.eliminar(id);

        if (!eliminado) {
            throw new FormaNoEncontradaException(
                    "No se encontro el circulo para eliminar");
        }
    }

    // Validar radio
    private void validarRadio(double radio)
            throws MedidaInvalidaException {

        if (!Double.isFinite(radio) || radio <= 0) {
            throw new MedidaInvalidaException(
                    "El radio debe ser un numero mayor que cero");
        }
    }

    // Validar identificador
    private void validarId(int id)
            throws FormaNoEncontradaException {

        if (id <= 0) {
            throw new FormaNoEncontradaException(
                    "El identificador del circulo no es valido");
        }
    }
}
