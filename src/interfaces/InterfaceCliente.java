/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

import java.util.List;
import sistema_tiendamass.entidades.Cliente;

/**
 *
 * @author BrayanLuis
 */
public interface InterfaceCliente {
       void insertar( Cliente c);

    List<Cliente> listar();

    Cliente buscar(int id);

    void eliminar(int id);
}
