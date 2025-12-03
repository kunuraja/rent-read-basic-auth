package com.raj.rentread.repository;

import com.raj.rentread.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {
    List<BookEntity> findByTitleContainingIgnoreCase(String title);
    List<BookEntity> findByAuthorContainingIgnoreCase(String author);
    List<BookEntity> findByGenreIgnoreCase(String genre);
    List<BookEntity> findByAvailabilityStatus(String availabilityStatus);
}
