package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO
{
  // ── INSERT ─────────────────────────────────────────────────────────────────
  // id is AUTO GENERATED — do NOT set id before calling insertProduct()
  public void insertProduct(Product product)
  {
    Transaction tx = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession())
    {
      tx = session.beginTransaction();
      session.save(product);           // Hibernate sets id automatically
      tx.commit();
      System.out.println("Product Inserted Successfully --> " + product);
    }
    catch (Exception e)
    {
      if (tx != null) tx.rollback();
      System.err.println("Insert Failed: " + e.getMessage());
      e.printStackTrace();
    }
  }

  // ── UPDATE ─────────────────────────────────────────────────────────────────
  // Set the id of the product you want to update before calling updateProduct()
  public void updateProduct(Product product)
  {
    Transaction tx = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession())
    {
      tx = session.beginTransaction();
      session.update(product);
      tx.commit();
      System.out.println("Product Updated Successfully --> " + product);
    }
    catch (Exception e)
    {
      if (tx != null) tx.rollback();
      System.err.println("Update Failed: " + e.getMessage());
      e.printStackTrace();
    }
  }

  // ── FIND BY ID ─────────────────────────────────────────────────────────────
  public Product getProductById(int id)
  {
    try (Session session = HibernateUtil.getSessionFactory().openSession())
    {
      Product p = session.get(Product.class, id);
      if (p != null)
        System.out.println("Product Found --> " + p);
      else
        System.out.println("No Product found with id: " + id);
      return p;
    }
    catch (Exception e)
    {
      System.err.println("Fetch Failed: " + e.getMessage());
      return null;
    }
  }
}
