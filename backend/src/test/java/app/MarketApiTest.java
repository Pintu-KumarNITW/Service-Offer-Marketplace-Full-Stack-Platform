package app;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import app.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(
  properties = {
    "spring.datasource.url=jdbc:h2:mem:t",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
  }
)
@AutoConfigureMockMvc
class MarketApiTest {

  @Autowired
  MockMvc mvc;

  @Autowired
  JwtService jwt;

  private String register(String name, String role) throws Exception {
    var body = "{\"username\":\"%s\",\"password\":\"password1\",\"role\":\"%s\"}".formatted(
      name,
      role
    );
    mvc
      .perform(post("/api/auth/register").contentType("application/json").content(body))
      .andExpect(status().isOk());
    return "Bearer " + jwt.create(name, role);
  }

  @Test
  void providerPostsAndUserBooks() throws Exception {
    var provider = register("ravi", "PROVIDER");
    var user = register("asha", "USER");
    var offer = "{\"title\":\"Plumbing\",\"price\":500}";
    mvc
      .perform(
        post("/api/offers")
          .header("Authorization", user)
          .contentType("application/json")
          .content(offer)
      )
      .andExpect(status().isForbidden());
    mvc
      .perform(
        post("/api/offers")
          .header("Authorization", provider)
          .contentType("application/json")
          .content(offer)
      )
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.provider").value("ravi"));
    mvc
      .perform(post("/api/offers/1/book").header("Authorization", user))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.customer").value("asha"));
  }

  @Test
  void rejectsShortPassword() throws Exception {
    mvc
      .perform(
        post("/api/auth/register")
          .contentType("application/json")
          .content("{\"username\":\"x\",\"password\":\"1\",\"role\":\"USER\"}")
      )
      .andExpect(status().isBadRequest());
  }
}
