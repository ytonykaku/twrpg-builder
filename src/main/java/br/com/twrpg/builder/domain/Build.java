package br.com.twrpg.builder.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

@Entity
@Data
public class Build {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hero_name")
    private String heroName;

    private String type;

    @Column(name = "build_order")
    private int order;

    private String stat;

    private String version;

    @Lob
    @Column(length = 4096)
    private String items;
    
    @Lob
    @Column(length = 1024)
    private String description;
}