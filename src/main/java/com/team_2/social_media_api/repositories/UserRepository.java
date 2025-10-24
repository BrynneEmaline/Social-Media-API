package com.team_2.social_media_api.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.team_2.social_media_api.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	User findByCredentialsUsername(String username);

	Optional<User> findByCredentials_UsernameIgnoreCase(String username);

}
