package com.mabdtek.entity;


import jakarta.persistence.*;

@Entity
@Table(name="comicsContributorRole")
public class ComicsContributorRole
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "contributorrole_id", nullable = false)
    private ContributorRole contributorRole;

    @ManyToOne
    @JoinColumn(name = "comics_id", nullable = false)
    private Comics comics;

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public ContributorRole getContributorRole()
    {
        return contributorRole;
    }

    public void setContributorRole(ContributorRole contributorRole)
    {
        this.contributorRole = contributorRole;
    }

    public Comics getComics()
    {
        return comics;
    }

    public void setComics(Comics comics)
    {
        this.comics = comics;
    }

}
