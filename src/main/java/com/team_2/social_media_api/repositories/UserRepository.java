package com.team_2.social_media_api.repositories;

import com.team_2.social_media_api.entities.User;
import com.team_2.social_media_api.entities.Hashtag;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
	
	Optional<Hashtag> findByLabelIgnoreCase(String label);

}
