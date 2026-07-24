package com.example.publishsystem.entity;

import com.example.publishsystem.enums.PublicationStatus;
import jakarta.persistence.*;

import java.time.LocalDate;

@Table(name = "publications")
@Entity
public class PublicationEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_ID")
    private Long userID;

    @Column(name = "category")
    private String category;

    @Column(name = "creation_Date")
    private LocalDate creationDate;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private Long price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private PublicationStatus status;

    public PublicationEntity() {
    }

    public PublicationEntity(Long id,
                             Long userID,
                             LocalDate creationDate,
                             String category,
                             String name,
                             String description,
                             Long price,
                             PublicationStatus status
    ) {
        this.id = id;
        this.userID = userID;
        this.creationDate = creationDate;
        this.category = category;
        this.name = name;
        this.description = description;
        this.price = price;
        this.status = status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Long getUserID() {
        return userID;
    }

    public void setUserID(Long userID) {
        this.userID = userID;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public PublicationStatus getStatus() {
        return status;
    }

    public void setStatus(PublicationStatus status) {
        this.status = status;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
