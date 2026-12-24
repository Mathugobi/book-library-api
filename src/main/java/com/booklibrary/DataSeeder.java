package com.booklibrary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired
    BookRepo repo ;

    @Override
    public void run(String... args) throws Exception {

        BookEntity entity = new BookEntity();
        entity.setTitle("One Piece");
        entity.setAuthor("ODA");
        entity.setPrice(1000.0);
        if(repo.count()==0) {
            repo.save(entity);
        }

    }

}
