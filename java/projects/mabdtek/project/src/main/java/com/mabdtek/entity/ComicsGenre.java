package com.mabdtek.entity;


import jakarta.persistence.*;

@Entity
@Table(name="comicsGenre")
public class ComicsGenre
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "comics_id", nullable = false)
    private Comics comics;

    @ManyToOne
    @JoinColumn(name = "genre_id", nullable = false)
    private Genre genre;

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public Comics getComics()
    {
        return comics;
    }

    public void setComics(Comics comics)
    {
        this.comics = comics;
    }

    public Genre getGenre()
    {
        return genre;
    }

    public void setGenre(Genre genre)
    {
        this.genre = genre;
    }

}
