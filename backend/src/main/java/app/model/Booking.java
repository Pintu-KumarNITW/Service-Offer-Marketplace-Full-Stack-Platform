package app.model;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = { "offer_id", "customer_id" }))
public class Booking {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @ManyToOne
  public Offer offer;

  @ManyToOne
  public User customer;
}
