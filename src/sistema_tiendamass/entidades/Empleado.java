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
public class Empleado  extends Persona{
    public double sueldo;
        private List<Venta>listVentas;
     static int contador;
     static{
         
         contador =0;
         }

    public Empleado(int id, String nombre, String dni, String telefono, double sueldo) {
        super(id, nombre, dni, telefono);
        this.sueldo = sueldo;
        if(id> contador)
        {contador = id;}
        
    }
    
        public Empleado( String nombre, String dni, String telefono, double sueldo) {
          super(contador++, nombre, dni, telefono);
                   this.sueldo = sueldo;
        }
                public Empleado( String nombre, String dni, String telefono) {
          this( nombre, dni, telefono ,0.000000000 );
          
        }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Empleado.contador = contador;
    }
        
        
}