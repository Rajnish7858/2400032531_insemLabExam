package com.klef.fsad.exam;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "product")
public class Product
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)  // id is AUTO GENERATED
  @Column(name = "id")
  private int id;

  @Column(name = "name", nullable = false, length = 100)
  private String name;

  @Column(name = "status", nullable = false, length = 50)
  private String status;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  // ── Default Constructor (Hibernate requires this) ─────────────────────────
  public Product()
  {
  }

  // ── Parameterized Constructor ─────────────────────────────────────────────
  public Product(String name, String status, String description)
  {
    this.name        = name;
    this.status      = status;
    this.description = description;
  }

  // ── Getters & Setters ─────────────────────────────────────────────────────

  public int getId()
  {
    return id;
  }

  public void setId(int id)
  {
    this.id = id;
  }

  public String getName()
  {
    return name;
  }

  public void setName(String name)
  {
    this.name = name;
  }

  public String getStatus()
  {
    return status;
  }

  public void setStatus(String status)
  {
    this.status = status;
  }

  public String getDescription()
  {
    return description;
  }

  public void setDescription(String description)
  {
    this.description = description;
  }

  // ── toString ──────────────────────────────────────────────────────────────

  @Override
  public String toString()
  {
    return "Product [id=" + id
        + ", name=" + name
        + ", status=" + status
        + ", description=" + description + "]";
  }
}
