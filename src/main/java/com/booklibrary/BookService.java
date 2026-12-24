package com.booklibrary;


import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

class BookNotFoundException extends RuntimeException
{
    BookNotFoundException(String msg)
    {
        super(msg);
    }
}
@Service
public class BookService {
    private final ModelMapper mapper;
    private final BookRepo repo;
    private final ModelMapper modelMapper;

    BookService(BookRepo repo, ModelMapper mapper, ModelMapper modelMapper)
    {
        this.repo = repo;
        this.mapper = mapper;
        this.modelMapper = modelMapper;
    }

    public BookResponseDTO addBook(BookRequestDTO dtoBook)
    {
        BookEntity book = mapper.map(dtoBook,BookEntity.class);
        book = repo.save(book);
        return mapper.map(book,BookResponseDTO.class);
    }

    public List<BookResponseDTO> getAllBooks()
    {
        return repo.findAll().stream()
                            .map(book -> mapper.map(book,BookResponseDTO.class))
                            .toList();
    }

    public BookResponseDTO getBookById(Long id) {
        BookEntity book = repo.findById(id)
                .orElseThrow(()->new BookNotFoundException("Book not found with id " + id));
        return mapper.map(book,BookResponseDTO.class);
    }

    public BookResponseDTO updateBook(Long id , BookRequestDTO dtoBook){
        BookEntity updated = repo.findById(id).orElseThrow(()->new BookNotFoundException("Book not found with id " + id));
        updated.setAuthor(dtoBook.getAuthor());
        updated.setTitle(dtoBook.getTitle());
        updated.setPrice(dtoBook.getPrice());

        return mapper.map(repo.save(updated), BookResponseDTO.class);
    }

    public void deleteBook(Long id){
        if(!repo.existsById(id))
        {
            throw new BookNotFoundException("Book not found with id " + id);
        }
        repo.deleteById(id);
    }

    public Page<BookResponseDTO> getBooks(String title, int page, int size, String sortBy, String dir)
    {
        page = Math.max(page, 0);
        size = Math.min(Math.max(size, 1), 50);

        // allow only known fields to sort by
        List<String> allowed = List.of("id", "title", "price", "author");
        if (!allowed.contains(sortBy)) {
            sortBy = "id";
        }
        Sort s = null;
        if(dir.equalsIgnoreCase("ASC"))
        {
            s = Sort.by(sortBy).ascending();
        }
        else
        {
            s = Sort.by(sortBy).descending();
        }
        Page<BookEntity> list;
        Pageable pageable = PageRequest.of(page,size,s);
        if(title == null || title.isBlank())
        {
            list = repo.findAll(pageable);
        }
        else
        {
            list = repo.findByTitleContainingIgnoreCase(title,pageable);
        }
        return list.map(book -> modelMapper.map(book,BookResponseDTO.class));
    }
}
