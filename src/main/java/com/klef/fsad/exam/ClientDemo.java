package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        
    	SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        System.out.println("Session Factory Created!");

        int newRestaurantId = insertRecord(sessionFactory);
        
                if(newRestaurantId > 0) {
            updateRecord(sessionFactory, newRestaurantId, "Starbucks vijayawada", "Active");
        } else {
             updateRecord(sessionFactory, 1, "The Novotel Vijayawada", "Active");
        }
        
        sessionFactory.close();
        System.out.println("Session Factory Closed!");
    }
    
    private static int insertRecord(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        int generatedId = -1;
        
        try {
            transaction = session.beginTransaction();
            
                        Restaurant restaurant = new Restaurant();
            restaurant.setName("Spicy Treats");
            restaurant.setDate(new Date());
            restaurant.setStatus("Newly Opened");
            restaurant.setCuisine("Indian");
            
                        session.save(restaurant);
            
            transaction.commit();
            generatedId = restaurant.getId();
            System.out.println("Record inserted successfully with ID: " + generatedId);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
        
        return generatedId;
    }
    
    private static void updateRecord(SessionFactory sessionFactory, int id, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
                String hql = "UPDATE Restaurant SET name = :restaurantName, status = :restaurantStatus WHERE id = :restaurantId";
            Query query = session.createQuery(hql);
            
                        query.setParameter("restaurantName", newName);
            query.setParameter("restaurantStatus", newStatus);
            query.setParameter("restaurantId", id);
            
            int result = query.executeUpdate();
            
            transaction.commit();
            System.out.println("Records updated successfully. Rows affected: " + result);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
