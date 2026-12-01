package com.mabdtek.entity;


import jakarta.persistence.*;

@Entity
@Table(name="contributorRole")
public class ContributorRole
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "contributor_id", nullable = false)
    private Contributor contributor;

    @Column(length = 255, nullable = false)
    private String role;

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public Contributor getContributor()
    {
        return contributor;
    }

    public void setContributor(Contributor contributor)
    {
        this.contributor = contributor;
    }

    public String getRole()
    {
        return role;
    }

    public void setRole(String role)
    {
        this.role = role;
    }

}
