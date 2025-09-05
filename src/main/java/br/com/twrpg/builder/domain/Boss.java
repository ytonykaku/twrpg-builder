package br.com.twrpg.builder.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

@Entity
@Data
public class Boss {

    @Id
    private String id;

    private String name;

    private String level;

    private String category;

    private String type;

    private String location;

    @Lob
    @Column(length = 2048)
    private String stats;
    
    @Lob
    @Column(length = 2048)
    private String drops;

    @Lob
    @Column(length = 2048)
    private String spells;

    @Lob
    @Column(length = 2048)
    private String minions;
}