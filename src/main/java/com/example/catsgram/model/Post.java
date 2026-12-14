package com.example.catsgram.model;


import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;

import java.time.Instant;
import java.time.LocalDate;

public class Post {

    private Integer id;
    private final User author; // автор
    private LocalDate creationDate; //дата создания
    private String description; // описание
    private String photoUrl; // url фотографии

    public Post(User author, LocalDate creationDate, String description, String photoUrl){
        this.author = author;
        this.creationDate = LocalDate.now();
        this.description = description;
        this.photoUrl = photoUrl;
    }

    public Post(Integer id, User author, String description, String photoUrl, LocalDate creationDate){
        this.id = id;
        this.author = author;
        this.description = description;
        this.photoUrl = photoUrl;
        this.creationDate=creationDate;
    }

    public LocalDate getCreationDate(){
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getAuthor(){
        return author;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
