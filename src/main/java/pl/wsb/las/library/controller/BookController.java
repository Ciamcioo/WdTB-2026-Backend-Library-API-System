package pl.wsb.las.library.controller;

import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.service.BookServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/api/")
class BookController {

   private final BookServiceImpl service;

   public BookController(final BookServiceImpl service) {
      this.service = service;
   }

   @GetMapping("/author/books")
   public List<BookDTO> getAllBookWrittenByAuthorWithLastName(@NotBlank String lastName) {
      return service.getBooksForAuthor(lastName);
   }


}
