package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.dao.ProductDAO;
import com.inventory.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        ProductDAO dao = new ProductDAO();

        dao.sortPriceAsc(session);
        dao.sortPriceDesc(session);
        dao.sortQuantity(session);
        dao.firstThree(session);
        dao.countProducts(session);

        session.close();
        factory.close();
    }
}