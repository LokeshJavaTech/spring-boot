package com.lokesh.spring_boot.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="user_data")
@Builder @Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String mobileNumber;
    private String city;

    /*
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="skill_id")        // If @JoinColumn is not provided, then default column name = skill_id
    private Skill skill;
    */

    /*
    @OneToMany(cascade = CascadeType.ALL)
     */
    /*
    @JoinTable(name="user_skill",
               joinColumns = @JoinColumn(name = "u_id"),
               inverseJoinColumns = @JoinColumn(name = "s_id"))
     */
    /*
    @JoinColumn(name = "fk_u_id", referencedColumnName = "id")
     */
    @OneToMany(cascade = CascadeType.ALL)
    private List<Skill> skillList;

}
