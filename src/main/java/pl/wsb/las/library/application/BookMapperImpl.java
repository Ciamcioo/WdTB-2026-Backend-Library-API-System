package pl.wsb.las.library.application;

import org.springframework.stereotype.Component;
import pl.wsb.las.library.domain.AddBookDTO;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.domain.BookTypeGrouping;
import pl.wsb.las.library.domain.BookTypeReportDTO;
import pl.wsb.las.library.entity.Book;
import pl.wsb.las.library.entity.Type;

@Component
class BookMapperImpl implements BookMapper {

    @Override
    public BookDTO mapEntityToBookDto(Book entity) {
        return new BookDTO(
                entity.getIsbn(),
                entity.getTitle(),
                entity.getPages(),
                entity.getPublishYear(),
                entity.getType()
        );
    }

    @Override
    public Book mapAddBookDtoToEntity(AddBookDTO dto) {
        Book book = new Book();
        book.setIsbn(dto.isbn());
        book.setTitle(dto.title());
        book.setPages(dto.pages());
        book.setPublishYear(dto.publishYear());
        book.setType(Type.valueOf(dto.type().toUpperCase()));
        return book;
    }

    @Override
    public BookTypeReportDTO mapGroupingToBookTypeReportDto(BookTypeGrouping grouping) {
        return new BookTypeReportDTO(
                grouping.getType(),
                grouping.getTypeCount(),
                grouping.getAvgNumberOfPages()
        );
    }
}
