
package procedimientosCRUD;

import principal.Conexion;

import java.sql.Date;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.CallableStatement;


public class ActualizarUsuario {
    
    public void actualizar(int id, String nombre, String apellido, String email, String telefono,
                       Date fechaNacimiento, String genero, double salario){
        
        try{
            Connection con = Conexion.conexion();
            CallableStatement cs = con.prepareCall("{call actualizar_usuario (?,?,?,?,?,?,?,?)}");
            
            cs.setInt(1, id);          
            cs.setString(2, nombre);
            cs.setString(3, apellido);
            cs.setString(4, email);
            cs.setString(5, telefono);
            cs.setDate(6, fechaNacimiento);
            cs.setString(7, genero);
            cs.setDouble(8, salario);
            cs.execute();
            
            cs.close();
            con.close();
        }
        catch(SQLException e){
            e.printStackTrace();
            
        }
    }
    
    
}
