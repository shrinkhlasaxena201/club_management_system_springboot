package com.example.clubmanagement.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Club {

    @Id
    private int id;
    private String name;
    private String counsellor;
    private String category;

    public Club() {
    }

    public Club(int id, String name, String counsellor, String category) {
        this.id = id;
        this.name = name;
        this.counsellor = counsellor;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCounsellor() {
        return counsellor;
    }

    public void setCounsellor(String counsellor) {
        this.counsellor = counsellor;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}