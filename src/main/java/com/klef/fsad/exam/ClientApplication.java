package com.klef.fsad.exam;

public class ClientApplication
{
  public static void main(String[] args)
  {
    ProductDAO dao = new ProductDAO();

    System.out.println("==============================");
    System.out.println("  Hibernate Product CRUD Demo ");
    System.out.println("==============================");

    // ── 1. INSERT Products (id is AUTO GENERATED) ─────────────────────────
    System.out.println("\n--- INSERT PRODUCTS ---");

    Product p1 = new Product("Laptop", "Available", "Dell Inspiron 15 Laptop");
    dao.insertProduct(p1);
    System.out.println("Generated ID for p1 = " + p1.getId());

    Product p2 = new Product("Keyboard", "In Stock", "Mechanical RGB Keyboard");
    dao.insertProduct(p2);
    System.out.println("Generated ID for p2 = " + p2.getId());

    Product p3 = new Product("Mouse", "Out of Stock", "Wireless Optical Mouse");
    dao.insertProduct(p3);
    System.out.println("Generated ID for p3 = " + p3.getId());

    // ── 2. UPDATE a Product ───────────────────────────────────────────────
    System.out.println("\n--- UPDATE PRODUCT ---");

    Product toUpdate = dao.getProductById(p1.getId());
    if (toUpdate != null)
    {
      toUpdate.setName("Gaming Laptop");
      toUpdate.setStatus("Limited Stock");
      toUpdate.setDescription("Asus ROG Gaming Laptop - Updated");
      dao.updateProduct(toUpdate);
    }

    // ── 3. Verify Final State ─────────────────────────────────────────────
    System.out.println("\n--- FINAL FETCH ---");
    dao.getProductById(p1.getId());

    // ── Shutdown ──────────────────────────────────────────────────────────
    HibernateUtil.shutdown();
    System.out.println("\nApplication Completed Successfully.");
  }
}
