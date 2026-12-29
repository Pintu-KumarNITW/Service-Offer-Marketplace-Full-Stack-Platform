package app.controller;

import app.dto.Dtos;
import app.service.MarketService;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MarketController {

  private final MarketService s;

  public MarketController(MarketService s) {
    this.s = s;
  }

  @PostMapping("/auth/register")
  public Dtos.Token register(@Valid @RequestBody Dtos.Register r) {
    return s.register(r);
  }

  @PostMapping("/auth/login")
  public Dtos.Token login(@Valid @RequestBody Dtos.Login r) {
    return s.login(r);
  }

  @GetMapping("/offers")
  public List<Dtos.OfferOut> offers() {
    return s.offers();
  }

  @PostMapping("/offers")
  public Dtos.OfferOut create(@Valid @RequestBody Dtos.OfferIn in, Authentication a) {
    return s.create(in, a.getName());
  }

  @PostMapping("/offers/{id}/book")
  public Dtos.BookingOut book(@PathVariable Long id, Authentication a) {
    return s.book(id, a.getName());
  }

  @GetMapping("/bookings")
  public List<Dtos.BookingOut> bookings(Authentication a) {
    return s.mine(a.getName());
  }
}
