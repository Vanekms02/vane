
package Citas;
import Conexion.*;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CitasDAO {
    Citas_Model per = new Citas_Model();
    CrearConexion con = new CrearConexion();
    
    public List<Citas_Model> obtenerTodos() { 
        List<Citas_Model> lista = new ArrayList<>();
        String sql = "SELECT * FROM citas";
        
        try(Connection conn = con.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            
            while (rs.next()){
                Citas_Model pac = new Citas_Model(
                rs.getInt("id"),
                rs.getInt("id_paciente"),
                rs.getDate("fecha_cita"),
                rs.getString("descripcion"),
                rs.getString("estadoCita")
                );
            lista.add(pac);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return lista;
    }
    
    public Citas_Model Obtener1(int id) throws SQLException{ 
        Citas_Model pac = new Citas_Model(); 
        String sql = "SELECT * FROM citas WHERE id = ?"; 
        
        try(Connection conn = con.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql)){ 
            
            ps.setInt(1, id); 
                
            ResultSet rs = ps.executeQuery(); 
            
            while (rs.next()){ 
                pac.setId(rs.getInt("id"));
                pac.setIdPaciente(rs.getInt("id_paciente"));
                pac.setFechaCita(rs.getDate("fecha_cita"));
                pac.setDescripcion(rs.getString("descripcion"));
                pac.setEstadoCita(rs.getString("estadoCita"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return pac;
    }
    
    public boolean guardar(Citas_Model pac) throws SQLException{
        String sql = "INSERT INTO citas(id_paciente, fecha_cita, descripcion, estadoCita) values (?, ?, ?, ?)"; //query
        
        try{ 
            Connection conn = con.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, pac.getIdPaciente());
            ps.setDate(2, pac.getFechaCita());
            ps.setString(3, pac.getDescripcion());
            ps.setString(4, pac.getEstadoCita());
            
            ps.executeUpdate(); 
            return true;
        }catch(SQLException e){
            e.printStackTrace();
        }
       return false;
    }
    
    public boolean actualizar(Citas_Model pac) throws SQLException{ //lo mismo que los anteriores
        String sql = "update citas set id_paciente = ?, fecha_cita = ?, descripcion = ?, estadoCita= ? where id = ?";
        
        try(Connection conn = con.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setInt(1, pac.getIdPaciente());
            ps.setDate(2, pac.getFechaCita());
            ps.setString(3, pac.getDescripcion());
            ps.setString(4, pac.getEstadoCita());
            ps.setInt(5, pac.getId());
            
            ps.executeUpdate();
            return true;
        }catch(SQLException e){
            e.printStackTrace();
        }
       return false;
    }
    
    public boolean borrar(int id) throws SQLException{ 
        String sql = "delete from citas where id = ?";
        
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
