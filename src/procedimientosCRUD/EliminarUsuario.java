
package procedimientosCRUD;

import principal.Conexion;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.CallableStatement;
        
public class EliminarUsuario {
    
    public void eliminar(int id) {
        try {
            Connection con = Conexion.conexion();
            CallableStatement cs = con.prepareCall("{call eliminar_usuario(?)}");
            cs.setInt(1, id);
            cs.execute();
            System.out.println("Usuario eliminado correctamente.");
            
            cs.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
}
