package demo.library;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Boot-built MockMvc with the full filter chain. */
@SpringBootTest
@AutoConfigureMockMvc
class BookApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void listsBooks() throws Exception {
        mvc.perform(get("/api/books")).andExpect(status().isOk()).andExpect(jsonPath("$[0].author").value("Hunt"));
    }

    @Test
    void getsOneBook() throws Exception {
        mvc.perform(get("/api/books/2")).andExpect(status().isOk()).andExpect(jsonPath("$.title").value("Refactoring"));
    }

    @Test
    void missingBookIs404() throws Exception {
        mvc.perform(get("/api/books/999")).andExpect(status().isNotFound());
    }

    @Test
    void bookWithoutTitleIs400() throws Exception {
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content("{\"author\":\"x\"}"))
                .andExpect(status().isBadRequest());
    }
}
