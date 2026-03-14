package com.inventory.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;

public class ProductDAO {

    // Sort by price ascending
    public void sortPriceAsc(Session session) {

        String hql = "FROM Product p ORDER BY p.price ASC";

        List<Product> list = session.createQuery(hql, Product.class).list();

        for(Product p : list) {
            System.out.println(p);
        }
    }

    // Sort by price descending
    public void sortPriceDesc(Session session) {

        String hql = "FROM Product p ORDER BY p.price DESC";

        List<Product> list = session.createQuery(hql, Product.class).list();

        for(Product p : list) {
            System.out.println(p);
        }
    }

    // Sort by quantity
    public void sortQuantity(Session session) {

        String hql = "FROM Product p ORDER BY p.quantity DESC";

        List<Product> list = session.createQuery(hql, Product.class).list();

        for(Product p : list) {
            System.out.println(p.getName() + " - " + p.getQuantity());
        }
    }

    // Pagination (first 3 products)
    public void firstThree(Session session) {

        Query<Product> query = session.createQuery("FROM Product", Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> list = query.list();

        for(Product p : list) {
            System.out.println(p);
        }
    }

    // Count products
    public void countProducts(Session session) {

        String hql = "SELECT COUNT(p) FROM Product p";

        Long count = session.createQuery(hql, Long.class).uniqueResult();

        System.out.println("Total Products: " + count);
    }
}