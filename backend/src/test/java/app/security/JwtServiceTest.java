package app.security;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtServiceTest {

  @org.junit.jupiter.api.Test
  void tokenRoundTrip() {
    var jwt = new JwtService("test-secret-test-secret-test-secret-1");
    assertEquals("asha", jwt.read(jwt.create("asha", "USER")).getSubject());
  }
}
