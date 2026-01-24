/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import model.entidades.Aeropuerto;
import model.entidades.Usuario;
import model.entidades.Vuelo;

/**
 *
 * @author sebas
 */
public interface IDataLoader {
    List<Usuario> cargarUsuarios();
    List<Vuelo> cargarVuelos();
    List<Aeropuerto> cargarAeropuertos();
    
}
