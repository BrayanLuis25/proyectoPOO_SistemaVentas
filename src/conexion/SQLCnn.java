/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import com.sun.jdi.connect.spi.Connection;

/*
 * @author BrayanLuis
 */
public  static class SQLCnn {



	           Connection c = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").getDeclaredConstructor().newInstance();
			String url = "jdbc:mysql://localhost:3306/BD_Chaofan";
			String user = "root";
			String pwd = "Brayan1999!";
			c = DriverManager.getConnection(url, user, pwd);
		} catch (ClassNotFoundException e) {
		    System.out.println("Error >> dirver no instalado"+ e.getMessage());
		} catch (SQLException e) {
			System.out.println("Error >> de conexion con la BD" + e.getMessage());
                }
		
		return c;
	}
}

    public void closeConnection(Connection c) {
        if (c != null) { // es dfiernete a vacio , entonces c esta lleno , si hay conexion
            try {
                c.close();
            } catch (SQLException e) {
                System.out.println("Problemas al cerrar la conexion");
            }
        }
    }
	/*Exacto, lo has entendido perfectamente. En ese código de Java, la lógica es:c != null: 
	 * Comprueba que la conexión sí existe (que no es un objeto vacío o nulo).Si "está lleno": 
	 * Significa que hay una conexión activa que ocupa recursos en la memoria o en la base de datos.c.close(): 
	 * Como la conexión existe, procedes a cerrarla para liberar esos recursos.Si no pusieras ese if (c != null), 
	 * y por alguna razón 
	 * la conexión nunca se abrió, el programa intentaría cerrar "nada" y lanzaría un error llamado NullPointerExcepti*/
	
	public static void main(String[] args) {
        SQLCnn cnn = new SQLCnn();
        Connection connection = null;
        try {
            connection = SQLCnn.getCnn();
            if (connection != null) {
                System.out.println("¡Conexión exitosa!");
            }
        } catch (Exception e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
        } finally {
            cnn.closeConnection(connection);
        }



        }
}

