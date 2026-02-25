package com.mycompany.jpatienda;

import com.mycompany.jpatienda.models.Producto;
import com.mycompany.jpatienda.models.ProductoDAO;

/**
 *
 * @author Ricardo
 */
public class JPATienda {

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO () ;

        // Insertar
        Producto pl = new Producto () ;
        pl.setNombre ("Laptop");
        pl.setPrecio(15000.50);
        dao.insertar (pl) ;

        // Buscar
        Producto buscado = dao.buscar (1) ;
        System. out.println ("Producto encontrado: " + buscado.getNombre () ) ;

        // Actualizar
        buscado.setPrecio (14000.00);
        dao.actualizar (buscado) ;

        // Eliminar
        dao.eliminar (1) ;
    }
}
