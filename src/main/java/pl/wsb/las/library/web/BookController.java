package pl.wsb.las.library.web;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import pl.wsb.las.library.domain.AddBookDTO;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.domain.BookTypeReportDTO;
import pl.wsb.las.library.application.BookService;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1")
class BookController {

   private final BookService service;

   public BookController(final BookService service) {
      this.service = service;
   }

   @GetMapping("/get/books")
   public List<BookDTO> getAllBookWrittenByAuthorWithLastName(@RequestParam @NotBlank String lastName) {
      return service.getBooksForAuthor(lastName);
   }

   @GetMapping("/books/{isbn}")
   public BookDTO getBookByIsbn(@PathVariable Long isbn) {
      return service.getBookByIsbn(isbn);
   }

   @GetMapping("/books/report")
   public List<BookTypeReportDTO> getBookTypeReport() {
      return service.getBookTypeReport();
   }

   @PostMapping("/add/book")
   @ResponseStatus(HttpStatus.CREATED)
   public void addNewBook(@RequestBody @Valid @NotNull AddBookDTO newBook) {
     service.addNewBook(newBook);
   }


}
