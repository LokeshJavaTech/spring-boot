package com.lokesh.spring_boot.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="word")
@Builder @Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String word;
    private String description;
}
