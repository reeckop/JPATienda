package com.mycompany.jpatienda.models;

import jakarta.persistence.*;

/**
 *
 * @author Ricardo
 */
public class ProductoDAO {
    private EntityManagerFactory emf = Persistence. createEntityManagerFactory("MyPU") ;
    
    public void insertar (Producto p) {
    EntityManager em = emf.createEntityManager () ;
    em. getTransaction () .begin () ;
    em.persist (p);
    em.getTransaction () .commit () ;
    em.close () ;
    }

    public Producto buscar (int id) {
    EntityManager em = emf.createEntityManager ();
    Producto p = em.find (Producto.class, id) ;
    em.close () ;
    return p;
    }

    public void actualizar (Producto p) {
    EntityManager em = emf. createEntityManager ();
    em.getTransaction () .begin () ;
    em.merge (p);
    em.getTransaction () . commit () ;
    em.close () ;
    }

    public void eliminar (int id) {
    EntityManager em = emf.createEntityManager ();
    Producto p = em.find(Producto.class, id);
    if (p != null) {    
    em.getTransaction () .begin () ;
    em. remove (p) ;
    em.getTransaction () .commit () ;
    }
    em.close () ;
    }
}
