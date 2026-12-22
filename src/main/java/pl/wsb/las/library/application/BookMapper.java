package pl.wsb.las.library.application;


import pl.wsb.las.library.domain.AddBookDTO;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.domain.BookTypeGrouping;
import pl.wsb.las.library.domain.BookTypeReportDTO;
import pl.wsb.las.library.entity.Book;

public interface BookMapper {

    BookDTO mapEntityToBookDto(Book entity);

    Book mapAddBookDtoToEntity(AddBookDTO dto);

    BookTypeReportDTO mapGroupingToBookTypeReportDto(BookTypeGrouping grouping);
}
