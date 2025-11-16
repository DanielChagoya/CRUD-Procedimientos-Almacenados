
package procedimientosCRUD;


import principal.Conexion;


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Types;


public class MostrarUsuarios {
    
    public void mostrar() {
    try {
        Connection con = Conexion.conexion();
        CallableStatement cs = con.prepareCall("{call mostrar_usuarios(?)}");
        cs.registerOutParameter(1, java.sql.Types.REF_CURSOR);

        cs.execute();
        
        ResultSet rs = (ResultSet) cs.getObject(1);
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id_usuario") +
                               " | Nombre: " + rs.getString("nombre") +
                               " | Apellido: " + rs.getString("apellido") +
                               " | Email: " + rs.getString("email"));
        }

        rs.close();
        cs.close();
        con.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    
}
