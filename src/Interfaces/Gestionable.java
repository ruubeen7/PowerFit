package Interfaces;

import java.util.List;

// Interfaz que deben implementar todos los DAO del proyecto
// Define las operaciones básicas que tiene cualquier entidad
public interface Gestionable<T> {
    void insertar(T objeto);
    List<T> listarTodos();
    void eliminar(int id);
}