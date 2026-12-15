package pl.wsb.las.handling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.las.library.application.AuthorNotFound;

@RestControllerAdvice
class ApiErrors {

   @ExceptionHandler(AuthorNotFound.class)
   public ProblemDetail notFound(AuthorNotFound exp) {
      return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exp.getMessage());
   }

   @ExceptionHandler(IllegalArgumentException.class)
   public ProblemDetail illegalArguments(AuthorNotFound exp) {
      return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_GATEWAY, exp.getMessage());
   }
}
