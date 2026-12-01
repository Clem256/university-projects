package com.mabdtek.repository;

import com.mabdtek.entity.ComicsContributorRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ComicsContributorRoleRepository extends JpaRepository<ComicsContributorRole, Integer>
{
    List<ComicsContributorRole> findByComics_Ean(String comicsEan);
    List<ComicsContributorRole> findByContributorRole_Id(Integer contributorRoleId);
    Optional<ComicsContributorRole> findByComics_EanAndContributorRole_Id(String comicsEan, Integer contributorRoleId);
}
