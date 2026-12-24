package com.booklibrary;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    private BookService service;

    @PostMapping("/add")
    public ResponseEntity<BookResponseDTO> addBook(@RequestBody @Valid BookRequestDTO book)
    {
        return new ResponseEntity<>(service.addBook(book), HttpStatus.CREATED );
    }

    @GetMapping("/all")
    public ResponseEntity<List<BookResponseDTO>> getAll()
    {
        return new ResponseEntity<>(service.getAllBooks(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDTO> getById(@PathVariable Long id) {
        return new ResponseEntity<>(service.getBookById(id),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDTO> updateBook(@PathVariable Long id , @RequestBody @Valid BookRequestDTO book) {
        return new ResponseEntity<>(service.updateBook(id,book),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpStatus deleteBook (@PathVariable Long id){
        service.deleteBook(id);
        return HttpStatus.OK;
    }

    @GetMapping("/books")
    public ResponseEntity<Page<BookResponseDTO>> getByTitle(@RequestParam(required = false) String title,
                                                            @RequestParam(required = false,defaultValue = "0") int page,
                                                            @RequestParam(required = false,defaultValue = "5") int size,
                                                            @RequestParam(required = false,defaultValue = "id") String sortBy,
                                                            @RequestParam(required = false,defaultValue = "ASC") String dir)
    {
        return new ResponseEntity<>(service.getBooks(title, page, size, sortBy, dir),HttpStatus.OK);
    }

}
