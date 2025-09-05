package br.com.twrpg.builder.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

@Entity
@Data
public class Hero {

    @Id
    private String id;

    private String name;

    private String heroClass;
    
    private String mainstat;

    private String color;

    private String icon;

    private String wearable;
    
    private String role;
    
    @Lob
    @Column(length = 1024)
    private String description;

    private String spec;
}