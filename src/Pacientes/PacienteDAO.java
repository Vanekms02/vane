
package Pacientes;
import Conexion.*;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {
    Paciente_Model per = new Paciente_Model();
    CrearConexion con = new CrearConexion();
    
    public List<Paciente_Model> obtenerTodos() { //ignorá esta funcion
        List<Paciente_Model> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes";
        
        try(Connection conn = con.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            
            while (rs.next()){
                Paciente_Model pac = new Paciente_Model(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("telefono"),
                rs.getString("direccion"),
                rs.getDate("fecha_nacimiento")
                );
            lista.add(pac);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return lista;
    }
    
    public Paciente_Model Obtener1(int id) throws SQLException{ 
        Paciente_Model pac = new Paciente_Model(); 
        String sql = "SELECT * FROM pacientes WHERE id = ?"; 
        
        try(Connection conn = con.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql)){ 
            
            ps.setInt(1, id); 
                
            ResultSet rs = ps.executeQuery(); 
            
            while (rs.next()){ 
                pac.setId(rs.getInt("id"));
                pac.setNombre(rs.getString("nombre"));
                pac.setApellido(rs.getString("apellido"));
                pac.setTelefono(rs.getString("telefono"));
                pac.setDireccion(rs.getString("direccion"));
                pac.setNacimiento(rs.getDate("fecha_nacimiento"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return pac;
    }
    
    public boolean guardar(Paciente_Model pac) throws SQLException{
        String sql = "INSERT INTO pacientes(nombre, apellido, telefono, direccion, fecha_nacimiento) values (?, ?, ?, ?, ?)"; //query
        
        try{ 
            Connection conn = con.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, pac.getNombre());
            ps.setString(2, pac.getApellido());
            ps.setString(3, pac.getTelefono());
            ps.setString(4, pac.getDireccion());
            ps.setDate(5, pac.getNacimiento());
            
            ps.executeUpdate(); 
            return true;
        }catch(SQLException e){
            e.printStackTrace();
        }
       return false;
    }
    
    public boolean actualizar(Paciente_Model pac) throws SQLException{ //lo mismo que los anteriores
        String sql = "update pacientes set nombre = ?, apellido = ?, telefono = ?, direccion = ?, fecha_nacimiento = ? where id = ?";
        
        try(Connection conn = con.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setString(1, pac.getNombre());
            ps.setString(2, pac.getApellido());
            ps.setString(3, pac.getTelefono());
            ps.setString(4, pac.getDireccion());
            ps.setDate(5, pac.getNacimiento());
            ps.setInt(6, pac.getId());
            
            ps.executeUpdate();
            return true;
        }catch(SQLException e){
            e.printStackTrace();
        }
       return false;
    }
    
    public boolean borrar(int id) throws SQLException{ 
        String sql = "delete from pacientes where id = ?";
        
        try(Connection conn = con.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setInt(1, id);
            
            ps.executeUpdate();
            return true;
        }catch(SQLException e){
            e.printStackTrace();
        }
       return false;
    }
    
    
}
