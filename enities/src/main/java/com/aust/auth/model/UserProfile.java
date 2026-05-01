package com.aust.auth.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cs_users_profiles")
public class UserProfile
{
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "f_name")
	private String fName;

	@Column(name = "passport_image")
	private String passportImage;

}
