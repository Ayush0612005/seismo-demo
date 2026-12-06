package demo.library;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Context-built MockMvc with servlet filters switched off (a common way to skip security filters in tests). */
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class BookNoFiltersTest {

    @Autowired
    MockMvc mvc;

    @Test
    void createsAndDeletesABook() throws Exception {
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Release It!\",\"author\":\"Nygard\",\"published\":\"2018-01-08\"}"))
                .andExpect(status().isCreated());
        mvc.perform(delete("/api/books/1")).andExpect(status().isNoContent());
        mvc.perform(delete("/api/books/1")).andExpect(status().isNotFound());
    }
}
