
package principal;

import procedimientosCRUD.MostrarUsuarios;
import procedimientosCRUD.ActualizarUsuario;
import procedimientosCRUD.EliminarUsuario;
import procedimientosCRUD.InsertarUsuario;

import java.sql.Connection;
import java.util.Scanner;
/**
 *
 * @author daniel
 */


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InsertarUsuario iu = new InsertarUsuario();
        ActualizarUsuario au = new ActualizarUsuario();
        MostrarUsuarios mu = new MostrarUsuarios();
        EliminarUsuario eu = new EliminarUsuario();
        
        System.out.println("CRUD Usuarios - Procedimientos Almacenados");
        System.out.println("1. Insertar usuario");
        System.out.println("2. Actualizar usuario");
        System.out.println("3. Mostrar usuarios");
        System.out.println("4. Eliminar usuario");
        System.out.print("Elige opción: ");
        int opcion = sc.nextInt();
        
        switch(opcion) {
            case 1:
                
                break;
            case 2:
               
                break;
            case 3:
                mu.mostrar();
                break;
            case 4:
                // pedir id y llamar a eu.eliminar(...)
                break;
            default:
                System.out.println("Opción inválida");
        }
        
        sc.close();
    }
}