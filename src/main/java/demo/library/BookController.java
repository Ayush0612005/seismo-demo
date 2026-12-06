package demo.library;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** A small in-memory book catalog. */
@RestController
@RequestMapping("/api/books")
public class BookController {

    public record Book(long id, String title, String author, LocalDate published, List<String> tags) {
    }

    public record NewBook(String title, String author, LocalDate published, List<String> tags) {
    }

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong(100);

    public BookController() {
        books.put(1L, new Book(1, "The Pragmatic Programmer", "Hunt", LocalDate.of(1999, 10, 20),
                List.of("craft", "classic")));
        books.put(2L, new Book(2, "Refactoring", "Fowler", LocalDate.of(1999, 7, 8), List.of("design")));
    }

    @GetMapping
    public List<Book> list() {
        return books.values().stream().sorted(Comparator.comparingLong(Book::id)).toList();
    }

    @GetMapping("/{id}")
    public Book get(@PathVariable("id") long id) {
        Book b = books.get(id);
        if (b == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "book " + id + " not found");
        }
        return b;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody NewBook body) {
        if (body.title() == null || body.title().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "title is required");
        }
        Book b = new Book(ids.incrementAndGet(), body.title(), body.author(), body.published(),
                body.tags() == null ? List.of() : body.tags());
        books.put(b.id(), b);
        return b;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") long id) {
        if (books.remove(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "book " + id + " not found");
        }
    }
}
