package com.example.clubmanagement.dto;



public class ClubDto {

    private int id;
    private String name;
    private String counsellor;
    private String category;

    public ClubDto() {
    }

    public ClubDto(int id, String name, String counsellor, String category) {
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

    public String getCounsellor() {
        return counsellor;
    }

    public String getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCounsellor(String counsellor) {
        this.counsellor = counsellor;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}