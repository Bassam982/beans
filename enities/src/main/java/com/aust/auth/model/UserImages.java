package com.aust.auth.model;

import jakarta.persistence.*;

@Entity
@Table(name="cs_user_image")
public class UserImages {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="image_path")
    private String imagePath;

    @OneToOne
    private AuthEntity authEntity;


}
