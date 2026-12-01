package com.mabdtek.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "readStatus")
public class ReadStatus
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "comics_id", nullable = false)
    private Comics comics;

    private Boolean read;

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public User getUser()
    {
        return user;
    }

    public void setUser(User user)
    {
        this.user = user;
    }

    public Comics getComics()
    {
        return comics;
    }

    public void setComics(Comics comics)
    {
        this.comics = comics;
    }

    public Boolean getRead()
    {
        return read;
    }

    public void setRead(Boolean read)
    {
        this.read = read;
    }

}
