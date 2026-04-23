package com.example.clubmanagement.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.clubmanagement.entity.Club;

public interface ClubRepository extends JpaRepository<Club, Integer> {

}