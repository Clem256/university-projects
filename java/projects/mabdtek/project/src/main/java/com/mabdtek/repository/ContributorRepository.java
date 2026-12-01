package com.mabdtek.repository;

import com.mabdtek.entity.Contributor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContributorRepository extends JpaRepository<Contributor, Integer> {
    java.util.Optional<Contributor> findByNameAndFirstName(String name, String firstName);
}
