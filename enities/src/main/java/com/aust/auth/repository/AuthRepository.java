package com.aust.auth.repository;

import com.aust.auth.model.AuthEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends JpaRepository<AuthEntity, Long>
{
	AuthEntity findByUsernameIgnoreCaseAndPassword(String username, String password);

	@Query(value = "select * from cs_users where upper(user_name) = upper(?1) and password = ?2",nativeQuery = true)
	AuthEntity getUser(String username,String password);

	AuthEntity findByUsernameAndPassword(String username, String password);

}
