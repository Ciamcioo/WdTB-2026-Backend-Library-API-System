package pl.wsb.las.library.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import pl.wsb.las.library.service.BookService;

@RestController
@RequestMapping("/api/")
class BookController {

   private final BookService service;

   public BookController(final BookService service) {
      this.service = service;
   }


}
