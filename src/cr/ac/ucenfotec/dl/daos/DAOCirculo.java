
package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.bl.entities.Circulo;
import cr.ac.ucenfotec.dl.DBAccess;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOCirculo {

    // Constructor
    public DAOCirculo() {
    }

    // Insertar circulo
    public int insertar(Circulo circulo) throws SQLException {

        String sql = "INSERT INTO t_circulos (radio) VALUES (?)";

        try (DBAccess acceso = Connector.crearAcceso()) {

            PreparedStatement sentencia =
                    acceso.prepararSentenciaConId(sql);

            sentencia.setDouble(1, circulo.getRadio());

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new SQLException(
                        "No se pudo guardar el circulo");
            }

            try (ResultSet resultado = sentencia.getGeneratedKeys()) {

                if (resultado.next()) {
                    return resultado.getInt(1);
                }

                throw new SQLException(
                        "No se pudo obtener el ID del circulo");
            }
        }
    }

    // Listar circulos
    public List<Circulo> listar() throws SQLException {

        List<Circulo> circulos = new ArrayList<>();

        String sql = "SELECT id, radio FROM t_circulos ORDER BY id";

        try (DBAccess acceso = Connector.crearAcceso()) {

            PreparedStatement sentencia =
                    acceso.prepararSentencia(sql);

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {

                    double radio = resultado.getDouble("radio");

                    Circulo circulo = new Circulo(radio);

                    circulos.add(circulo);
                }
            }
        }

        return circulos;
    }

    // Buscar circulo por ID
    public Circulo buscarPorId(int id) throws SQLException {

        String sql = "SELECT id, radio FROM t_circulos WHERE id = ?";

        try (DBAccess acceso = Connector.crearAcceso()) {

            PreparedStatement sentencia =
                    acceso.prepararSentencia(sql);

            sentencia.setInt(1, id);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {

                    double radio = resultado.getDouble("radio");

                    return new Circulo(radio);
                }
            }
        }

        return null;
    }

    // Actualizar circulo
    public boolean actualizar(int id, Circulo circulo)
            throws SQLException {

        String sql = "UPDATE t_circulos SET radio = ? WHERE id = ?";

        try (DBAccess acceso = Connector.crearAcceso()) {

            PreparedStatement sentencia =
                    acceso.prepararSentencia(sql);

            sentencia.setDouble(1, circulo.getRadio());
            sentencia.setInt(2, id);

            int filas = sentencia.executeUpdate();

            return filas > 0;
        }
    }

    // Eliminar circulo
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM t_circulos WHERE id = ?";

        try (DBAccess acceso = Connector.crearAcceso()) {

            PreparedStatement sentencia =
                    acceso.prepararSentencia(sql);

            sentencia.setInt(1, id);

            int filas = sentencia.executeUpdate();

            return filas > 0;
        }
    }
}
