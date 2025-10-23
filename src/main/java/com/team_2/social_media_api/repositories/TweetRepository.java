package com.team_2.social_media_api.repositories;

import com.team_2.social_media_api.entities.Tweet;
import com.team_2.social_media_api.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface TweetRepository extends JpaRepository<Tweet,Long> {

    List<Tweet> findAllByAuthorAndDeletedFalse(User author);

    List<Tweet> findAllByAuthorInAndDeletedFalse(Collection<User> following);

}
