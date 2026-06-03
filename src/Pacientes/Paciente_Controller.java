
package Pacientes;
import java.sql.SQLException;
import java.util.List;
import java.sql.Date;

public class Paciente_Controller {
    private final PacienteDAO dao = new PacienteDAO();
    
    public List<Paciente_Model> obtenerPersonas(){ 
        return dao.obtenerTodos(); 
    }
    
    public Paciente_Model obtener1 (int id) throws SQLException{ 
        return dao.Obtener1(id); 
    }
    
    public boolean guardar (String nombre, String apellido, String telefono, String direccion, Date fecha) throws SQLException{ 
        Paciente_Model per = new Paciente_Model(nombre, apellido, telefono, direccion, fecha); 
        return dao.guardar(per); 
    }
    
    public boolean actualizar (int id, String nombre,String apellido, String telefono, String direccion, Date fecha) throws SQLException{ 
        Paciente_Model per = new Paciente_Model(id, nombre, apellido, telefono, direccion, fecha);
        return dao.actualizar(per);
    }
   
    public boolean borrar (int id) throws SQLException{
        return dao.borrar(id);
    }
}
