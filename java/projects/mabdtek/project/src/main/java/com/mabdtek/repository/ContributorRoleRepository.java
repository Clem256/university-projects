package com.mabdtek.repository;

import com.mabdtek.entity.ContributorRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContributorRoleRepository extends JpaRepository<ContributorRole, Integer>
{
    Optional<ContributorRole> findByContributor_Id(Integer contributorId);
}
