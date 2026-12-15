package pl.wsb.las.library.domain;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddBookDTO(
        @NotNull
        Long isbn,
        @NotBlank(message = "Book title must be present")
        String title,
        @NotBlank(message = "Author first name must be present")
        String firstName,
        @NotBlank(message = "Author last name must be present")
        String lastName,
        @NotNull(message = "Number of pages must be defined for book.")
        @Min(value = 1L, message = "Book has to have at least one page.")
        Long pages,
        @NotNull(message = "Publish year must be present for a book.")
        @Min(value = 0L, message = "Book publish year must be defined after BC")
        Integer publishYear,
        String type
) {
}
