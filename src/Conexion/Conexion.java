
package Conexion;

import java.sql.SQLException;

public class Conexion {

    public static void main(String[] args) throws SQLException {
       CrearConexion con = new CrearConexion();
       con.getConnection();
    }
    
}
