/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.entidades.Aeropuerto;
import model.entidades.Usuario;

/**
 *
 * @author sebas
 */
public  class FileDataLoader implements IDataLoader {
    private final String RUTA_USUARIOS = "data/usuarios.csv";
    
    @Override
    public List<Usuario> cargarUsuarios(){
        List<Usuario> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_USUARIOS))) {
            String linea;
            // Opcional: br.readLine(); // Si tu CSV tiene encabezados (id, nombre, etc)
            
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                // Suponiendo que el CSV es: id, username, password, rol
                Usuario u = new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4]);
                lista.add(u);
            }
        } catch (IOException e) {
            System.err.println("Error al cargar usuarios: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<model.entidades.Vuelo> cargarVuelos() {
        // La lógica es similar, pero creando objetos de la clase Vuelo
        return new ArrayList<>(); 
    }
    @Override
    public List<Aeropuerto> cargarAeropuertos() {
        List<Aeropuerto> lista = new ArrayList<>();
        String rutaAeropuertos = "data/aeropuertos.csv";
    
        try (BufferedReader br = new BufferedReader(new FileReader(rutaAeropuertos))) {
            String linea;
            while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(",");
            // Suponiendo que el CSV es: codigo, nombre, ciudad
            Aeropuerto a = new Aeropuerto(datos[0], datos[1], datos[2], "Ecuador");
            lista.add(a);
        }
    } catch (IOException e) {
        System.err.println("Error al cargar aeropuertos: " + e.getMessage());
    }
    return lista;
}
}
