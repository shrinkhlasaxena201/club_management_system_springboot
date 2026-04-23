package com.example.clubmanagement.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.clubmanagement.dto.ClubDto;
import com.example.clubmanagement.entity.Club;
import com.example.clubmanagement.repository.ClubRepository;

@Service
public class ClubService {

    @Autowired
    private ClubRepository repo;

    public ClubDto saveClub(ClubDto dto) {

        Club club = new Club();
        club.setId(dto.getId());
        club.setName(dto.getName());
        club.setCounsellor(dto.getCounsellor());
        club.setCategory(dto.getCategory());

        Club saved = repo.save(club);

        ClubDto result = new ClubDto();
        result.setId(saved.getId());
        result.setName(saved.getName());
        result.setCounsellor(saved.getCounsellor());
        result.setCategory(saved.getCategory());

        return result;
    }

    public List<ClubDto> getAllClubs() {
        return repo.findAll().stream().map(club -> {
            ClubDto dto = new ClubDto();
            dto.setId(club.getId());
            dto.setName(club.getName());
            dto.setCounsellor(club.getCounsellor());
            dto.setCategory(club.getCategory());
            return dto;
        }).collect(Collectors.toList());
    }

    public void deleteClub(int id) {
        repo.deleteById(id);
    }
}