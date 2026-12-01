package com.mabdtek.repository;

import com.mabdtek.entity.ComicsGenre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ComicsGenreRepository extends JpaRepository<ComicsGenre, Integer>
{
    List<ComicsGenre> findByComics_Ean(String comicsEan);
    List<ComicsGenre> findByGenre_Id(Integer genreId);
    Optional<ComicsGenre> findByComics_EanAndGenre_Id(String comicsEan, Integer genreId);
}
