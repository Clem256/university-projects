package com.mabdtek.repository;

import com.mabdtek.entity.ReadStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReadStatusRepository extends JpaRepository<ReadStatus, Integer>
{
    List<ReadStatus> findByComics_Ean(String ean);
    List<ReadStatus> findByUser_Id(Integer userId);
    Optional<ReadStatus> findByUser_IdAndComics_Ean(Integer userId, String ean);
}
