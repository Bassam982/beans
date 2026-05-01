package com.aust.auth.repository;

import com.aust.auth.model.AuthEntity;
import com.aust.auth.model.UserImages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserImagesRepository extends JpaRepository<UserImages, Long>
{
    UserImages findByImagePathAndAuthEntity_passwordIsNull(String path);

    @Query(value = "select * from user_image u join cs_users c on u.user_id = c.id where u.path = :1 and c.password is null",nativeQuery = true)
    UserImages getAllImagesWithPasswordNull(String path);
}
