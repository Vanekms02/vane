
package Citas;
import java.sql.Date;

public class Citas_Model {
    int id;
    int idPaciente;
    Date fechaCita;
    String descripcion;
    String estadoCita;

    
    public Citas_Model(){
        this.id = 0;
        this.idPaciente = 0;
        this.fechaCita = null;
        this.descripcion = " ";
        this.estadoCita = " ";

    }
    
    public Citas_Model(int id){
        this.id = id;
    }
    
    public Citas_Model(int idPaciente, Date fechaCita, String descripcion, String estadoCita){
        this.idPaciente = idPaciente;
        this.fechaCita = fechaCita;
        this.descripcion = descripcion;
        this.estadoCita = estadoCita;
    }
    
    public Citas_Model(int id,int idPaciente, Date fechaCita, String descripcion, String estadoCita){
        this.id = id;
        this.idPaciente = idPaciente;
        this.fechaCita = fechaCita;
        this.descripcion = descripcion;
        this.estadoCita = estadoCita;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public Date getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(Date fechaCita) {
        this.fechaCita = fechaCita;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstadoCita() {
        return estadoCita;
    }

    public void setEstadoCita(String estadoCita) {
        this.estadoCita = estadoCita;
    }

    
}
