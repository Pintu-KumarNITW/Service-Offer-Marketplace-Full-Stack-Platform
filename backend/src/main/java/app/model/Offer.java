package app.model;

import jakarta.persistence.*;

@Entity
public class Offer {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  public String title;
  public int price;

  @ManyToOne
  public User provider;
}
