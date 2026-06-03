
package Conexion;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Connection;
import java.sql.SQLException;


public class CrearConexion {
    static Properties config = new Properties();
    
    String hostname=null;
    String port = null;
    String database = null;
    String username =null;
    String password = null;
    
    public CrearConexion(){
        try {
            InputStream in;
            String path ="D:\\Usuario\\Documents\\NetBeansProjects\\Fuchibol\\src\\Conexion\\ConfiguracionBase.properties";
            
            in = Files.newInputStream(Paths.get(path));
            
            config.load(in);
            
            loadProperties();
            
            in.close();
        } catch (IOException ex) {
            Logger.getLogger(CrearConexion.class.getName()).log(Level.SEVERE, null, ex);
        }       
    }
    
    public void loadProperties(){
        this.hostname= config.getProperty("hostname");
        this.port=config.getProperty("port");
        this.database= config.getProperty("database");
        this.username= config.getProperty("username");
        this.password = config.getProperty("password");
    }
    
    public Connection getConnection () throws SQLException{
        Connection cn;
        String DIRECCION = "jdbc:postgresql://"+hostname+":"+port+"/"+database;
        
        cn = DriverManager.getConnection(DIRECCION, username, password);
        
        System.out.println("CONECTADO");
        
        return cn;
    }
}

