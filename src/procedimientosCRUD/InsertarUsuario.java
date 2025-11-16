
package procedimientosCRUD;

import principal.Conexion;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.CallableStatement;

public class InsertarUsuario {
    
    public void insertar(String nombre, String apellido, String email, String telefono,
            Date fechaNacimiento, String genero, double salario){
        
        try{
            Connection con = Conexion.conexion();
            CallableStatement cs = con.prepareCall("{call crear_usuario(?, ?, ?, ?, ?, ?, ?)}");
            
            cs.setString(1, nombre);
            cs.setString(2, apellido);
            cs.setString(3, email);
            cs.setString(4, telefono);
            cs.setDate(5, fechaNacimiento);
            cs.setString(6, genero);
            cs.setDouble(7, salario);
            cs.execute();
            
            cs.close();
            con.close();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    
    
}
