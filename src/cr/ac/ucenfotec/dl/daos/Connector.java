
package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.dl.DBAccess;
import cr.ac.ucenfotec.utils.Utils;

import java.sql.SQLException;

public class Connector {

    // Constructor
    public Connector() {
    }

    // Crear acceso a la base de datos
    public static DBAccess crearAcceso() throws SQLException {

        // Obtener las propiedades de conexion
        String[] propiedades;

        try {
            propiedades = Utils.getProperties();

        } catch (Exception e) {
            throw new SQLException(
                    "No se pudieron cargar los datos de conexion", e);
        }

        // Verificar que las propiedades existan
        if (propiedades == null || propiedades.length != 5) {
            throw new SQLException(
                    "La configuracion de la base de datos no es valida");
        }

        for (String propiedad : propiedades) {
            if (propiedad == null) {
                throw new SQLException(
                        "Faltan propiedades de conexion");
            }
        }

        // Construir la direccion de MySQL
        String direccion = propiedades[0] + "//" +
                propiedades[1] + "/" +
                propiedades[2];

        // Obtener usuario y contrasenia
        String usuario = propiedades[3];
        String contrasenia = propiedades[4];

        // Crear el objeto DBAccess
        try {
            return new DBAccess(
                    direccion,
                    usuario,
                    contrasenia
            );

        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "No se encontro el controlador JDBC de MySQL", e);
        }
    }
}


