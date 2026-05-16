/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import com.sun.jdi.connect.spi.Connection;
import interfaces.InterfaceCliente;
import java.util.List;
import sistema_tiendamass.entidades.Cliente;

/**
 *
 * @author BrayanLuis
 */
public class ClienteDaoImpl implements InterfaceCliente{

    @Override
    public void insertar(Cliente c) {
        try{
            Connection cn= Conexion.getConexion();
             String sql = "INSERT INTO Consultorio(nombre,piso,ubicacion,capacidad,estado) VALUES(?,?,?,?,?)";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getDni());
            ps.setString(3, c.getTelefono());
            ps.setInt(4, c.getCorreo());
         

            ps.executeUpdate();
            cn.close();

        } catch(Exception e){
             System.out.println("Error: " + e);
            
        }
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Cliente> listar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Cliente buscar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void eliminar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
