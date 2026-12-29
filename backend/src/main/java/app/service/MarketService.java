package app.service;

import app.dto.Dtos;
import app.model.*;
import app.repository.*;
import app.security.JwtService;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MarketService {

  private final UserRepository users;
  private final OfferRepository offers;
  private final BookingRepository bookings;
  private final PasswordEncoder encoder;
  private final JwtService jwt;

  public MarketService(
    UserRepository u,
    OfferRepository o,
    BookingRepository b,
    PasswordEncoder e,
    JwtService j
  ) {
    users = u;
    offers = o;
    bookings = b;
    encoder = e;
    jwt = j;
  }

  private static ResponseStatusException fail(HttpStatus s, String m) {
    return new ResponseStatusException(s, m);
  }

  public Dtos.Token register(Dtos.Register r) {
    if (users.findByUsername(r.username()).isPresent()) throw fail(
      HttpStatus.CONFLICT,
      "Username taken"
    );
    User u = new User();
    u.username = r.username();
    u.password = encoder.encode(r.password());
    u.role = r.role();
    users.save(u);
    return new Dtos.Token(jwt.create(u.username, u.role), u.role);
  }

  public Dtos.Token login(Dtos.Login r) {
    User u = users
      .findByUsername(r.username())
      .filter(x -> encoder.matches(r.password(), x.password))
      .orElseThrow(() -> fail(HttpStatus.UNAUTHORIZED, "Wrong username or password"));
    return new Dtos.Token(jwt.create(u.username, u.role), u.role);
  }

  public List<Dtos.OfferOut> offers() {
    return offers.findAll().stream().map(Dtos.OfferOut::of).toList();
  }

  public Dtos.OfferOut create(Dtos.OfferIn in, String name) {
    Offer o = new Offer();
    o.title = in.title();
    o.price = in.price();
    o.provider = users.findByUsername(name).orElseThrow();
    return Dtos.OfferOut.of(offers.save(o));
  }

  public Dtos.BookingOut book(Long offerId, String name) {
    Booking b = new Booking();
    b.offer = offers
      .findById(offerId)
      .orElseThrow(() -> fail(HttpStatus.NOT_FOUND, "No such offer"));
    b.customer = users.findByUsername(name).orElseThrow();
    return Dtos.BookingOut.of(bookings.save(b));
  }

  public List<Dtos.BookingOut> mine(String name) {
    var list = new ArrayList<>(bookings.findByCustomerUsername(name));
    list.addAll(bookings.findByOfferProviderUsername(name));
    return list.stream().map(Dtos.BookingOut::of).toList();
  }
}
