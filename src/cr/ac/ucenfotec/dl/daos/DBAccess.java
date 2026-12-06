
package cr.ac.ucenfotec.dl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBAccess implements AutoCloseable {

    // Atributos
    private final Connection conexion;
    private Statement statement = null;
    private PreparedStatement preparedStatement = null;

    // Constructor
    public DBAccess(String direccion, String usuario,
                    String contrasenia)
            throws ClassNotFoundException, SQLException {

        // Cargar el controlador de MySQL
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establecer la conexion
        conexion = DriverManager.getConnection(
                direccion, usuario, contrasenia);
    }

    // Ejecutar instrucciones SQL sin parametros
    public void ejecutarStatement(String pStatement)
            throws SQLException {

        try {
            statement = conexion.createStatement();
            statement.executeUpdate(pStatement);

        } finally {
            if (statement != null) {
                statement.close();
                statement = null;
            }
        }
    }

    // Preparar instrucciones SQL con parametros
    public PreparedStatement prepararSentencia(String sql)
            throws SQLException {

        preparedStatement = conexion.prepareStatement(sql);

        return preparedStatement;
    }

    // Preparar un INSERT que devuelve el ID generado
    public PreparedStatement prepararSentenciaConId(String sql)
            throws SQLException {

        preparedStatement = conexion.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS
        );

        return preparedStatement;
    }

    // Cerrar la conexion y los recursos
    public void cerrarConexion() throws SQLException {

        try {
            if (preparedStatement != null) {
                preparedStatement.close();
                preparedStatement = null;
            }

            if (statement != null) {
                statement.close();
                statement = null;
            }

        } finally {
            conexion.close();
        }
    }

    // Permitir el uso de try-with-resources
    @Override
    public void close() throws SQLException {
        cerrarConexion();
    }
}
