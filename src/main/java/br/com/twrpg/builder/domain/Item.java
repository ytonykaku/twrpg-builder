package br.com.twrpg.builder.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

@Entity
@Data
public class Item {

    @Id
    private String id;

    private String name;
    
    private String koreanname;

    @Lob
    @Column(length = 1024)
    private String description;

    private String rank;
    
    private int grade;
    
    private String type;
    
    private String color;

    private String required_by; 

    private String stats;

    private String recipe;

    private String dropped_by;
}