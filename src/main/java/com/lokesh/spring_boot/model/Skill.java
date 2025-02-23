package com.lokesh.spring_boot.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="skill")
@Builder @Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
}
