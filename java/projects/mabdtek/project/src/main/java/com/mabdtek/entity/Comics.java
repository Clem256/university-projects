package com.mabdtek.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "comics")
public class Comics {

    @Id
    @Column(length = 255)
    private String ean;

    @Column(length = 255, nullable = false)
    private String seriesTitle;

    @Column(length = 255, nullable = false)
    private String albumTitle;

    @Column(length = 255)
    private String tome;

    @Column(name = "publication_date")
    private LocalDate publicationDate;

    @Column(length = 255)
    private String publisher;

    @ManyToMany
    @JoinTable(
        name = "comics_genre",
        joinColumns = @JoinColumn(name = "comics_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "comics_contributor",
        joinColumns = @JoinColumn(name = "comics_ean"),
        inverseJoinColumns = @JoinColumn(name = "contributor_id")
    )
    private Set<Contributor> contributors = new HashSet<>();

    public String getEan() {
        return ean;
    }

    public void setEan(String ean) {
        this.ean = ean;
    }

    public String getSeriesTitle() {
        return seriesTitle;
    }

    public void setSeriesTitle(String seriesTitle) {
        this.seriesTitle = seriesTitle;
    }

    public String getAlbumTitle() {
        return albumTitle;
    }

    public void setAlbumTitle(String albumTitle) {
        this.albumTitle = albumTitle;
    }

    public String getTome() {
        return tome;
    }

    public void setTome(String tome) {
        this.tome = tome;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }

    public Set<Contributor> getContributors() {
        return contributors;
    }

    public void setContributors(Set<Contributor> contributors) {
        this.contributors = contributors;
    }
}
