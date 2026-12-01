package com.mabdtek.repository;

import com.mabdtek.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Integer>
{
    List<Genre> findByComics_Ean(String ean);

    java.util.Optional<Genre> findByGenreName(String genreName);
}
