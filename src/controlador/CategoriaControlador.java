package controlador;

import dao.CategoriaDAO;
import dto.Categoria;
import java.util.List;

public class CategoriaControlador {
    // El DAO es quien se conecta a MySQL.
    private CategoriaDAO categoriaDAO = new CategoriaDAO();
    // crea un objeto Categoria con ID = 0 (el 0 es un ID temporal, ya que MySQL le asignará el real con AUTO_INCREMENT)
    public void registrar(String nombre) {
        categoriaDAO.insertar(new Categoria(0, nombre));
    }
    // Pide la lista al DAO y la imprime; si está vacía avisa al usuario
    public void listar() {
        List<Categoria> lista = categoriaDAO.listarTodos();
        if (lista.isEmpty()) System.out.println("No hay categorías.");
        else lista.forEach(System.out::println);
    }
    // Elimina directamente por ID; sin validación previa porque las categorías
    // podría haber añadido validación como en otros controladores, pero para categorías no lo he considerado necesario
    // si el ID no existe MySQL simplemente no borra nada y no pasa nada.
    public void eliminar(int id) {
        categoriaDAO.eliminar(id);
    }
    // Devuelve la lista completa para que App.java pueda mostrar las categorías disponibles al crear o modificar una actividad
    // (es el mismo método que listar() pero devuelve la lista en vez de imprimirla)
    public List<Categoria> obtenerTodos() {
        return categoriaDAO.listarTodos();
    }
}