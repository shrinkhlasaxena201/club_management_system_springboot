package com.example.clubmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.clubmanagement.dto.ClubDto;
import com.example.clubmanagement.service.ClubService;

@RestController
public class ClubController {

    @Autowired
    private ClubService service;

    @PostMapping("/addClub")
    public ClubDto addClub(@RequestBody ClubDto dto) {
        return service.saveClub(dto);
    }

    @GetMapping("/clubs")
    public List<ClubDto> getAllClubs() {
        return service.getAllClubs();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteClub(@PathVariable int id) {
        service.deleteClub(id);
        return "Club Deleted Successfully";
    }
}