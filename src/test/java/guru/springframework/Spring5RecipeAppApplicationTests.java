package guru.springframework;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Spring5RecipeAppApplicationTests {
    @Autowired
    private MockMvc mvc;

    @Test
    void rendersDefaultAndRescaledWeights() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(content().string(containsString("300 g")));
        mvc.perform(get("/").param("servings", "4")).andExpect(status().isOk())
                .andExpect(content().string(containsString("600 g")));
    }

    @Test
    void explainsLimitsAndRejectsMalformedCounts() throws Exception {
        mvc.perform(get("/").param("servings", "13")).andExpect(status().isOk())
                .andExpect(content().string(containsString("Choose between 1 and 12")));
        mvc.perform(get("/").param("servings", "half")).andExpect(status().isBadRequest());
    }
}
