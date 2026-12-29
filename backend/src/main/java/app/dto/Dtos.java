package app.dto;

import app.model.Booking;
import app.model.Offer;
import jakarta.validation.constraints.*;

public class Dtos {

  public record Register(
    @NotBlank String username,
    @NotBlank @Size(min = 8) String password,
    @Pattern(regexp = "USER|PROVIDER") @NotNull String role
  ) {}

  public record Login(@NotBlank String username, @NotBlank String password) {}

  public record Token(String token, String role) {}

  public record OfferIn(@NotBlank String title, @Positive int price) {}

  public record OfferOut(Long id, String title, int price, String provider) {
    public static OfferOut of(Offer o) {
      return new OfferOut(o.id, o.title, o.price, o.provider.username);
    }
  }

  public record BookingOut(Long id, String title, String customer) {
    public static BookingOut of(Booking b) {
      return new BookingOut(b.id, b.offer.title, b.customer.username);
    }
  }
}
