
package Citas;
import java.sql.SQLException;
import java.util.List;
import java.sql.Date;

public class Citas_Controller {
    private final CitasDAO dao = new CitasDAO();
    
    public List<Citas_Model> obtenerCitas(){ 
        return dao.obtenerTodos(); 
    }
    
    public Citas_Model obtener1 (int id) throws SQLException{ 
        return dao.Obtener1(id); 
    }
    
    public boolean guardar (int id_paciente, Date fecha, String descripcion, String estadoCita) throws SQLException{ 
        Citas_Model per = new Citas_Model(id_paciente, fecha, descripcion, estadoCita); 
        return dao.guardar(per); 
    }
    
    public boolean actualizar (int id, int id_paciente, Date fecha, String descripcion, String estadoCita) throws SQLException{ 
        Citas_Model per = new Citas_Model(id, id_paciente, fecha, descripcion, estadoCita);
        return dao.actualizar(per);
    }
   
    public boolean borrar (int id) throws SQLException{
        return dao.borrar(id);
    }
}
