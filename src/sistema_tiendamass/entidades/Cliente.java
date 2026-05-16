/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_tiendamass.entidades;

import java.util.List;
import sistema_tiendamass.clasesAbstractas.Persona;

/**
 *
 * @author BrayanLuis
 */
public class Cliente extends Persona {

    private String correo;
      private List<Venta>listVentas;

 static int contador;
 static {
     contador=0;
 }
 //caso 1 manteniendo el construcor con id
    public Cliente(int id, String nombre, String dni, String telefono, String correo) {
        super(id, nombre, dni, telefono);
        this.correo = correo;
       
        //sincornizando el contador al valor mayor
        //elijo el id manual, y el contador se ajusta a este valro
        if( id > contador) {
           contador = id;
        }
           
    }
    //Para este caso incrmenta en 1 al crea el objeto
     public Cliente( String nombre, String dni, String telefono, String correo) {
        super(contador++, nombre, dni, telefono);
       
        this.correo = correo;
      
        
       }
//caso 3 solo dice este mismo objeto redirige a otro constructor
    public Cliente(String nombre, String dni, String telefono) {
      
      this(nombre, dni,telefono,"xxxxx@gmail.com" );
/*✔ this(...) = redirigir a otro constructor,esdeecir llama al 
      otro constructor de esta misma calse para terminar de creamer, al de caso2
✔ No crea otro objeto
✔ Es el mismo objeto en construcción*/
       }
      
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
/*contadorrrrrrrrrrr*/
    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Cliente.contador = contador;
    }
    
    
}
