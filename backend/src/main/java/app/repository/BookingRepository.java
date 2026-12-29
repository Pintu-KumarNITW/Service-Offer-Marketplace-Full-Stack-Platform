package app.repository;

import app.model.Booking;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
  List<Booking> findByCustomerUsername(String u);
  List<Booking> findByOfferProviderUsername(String u);
}
