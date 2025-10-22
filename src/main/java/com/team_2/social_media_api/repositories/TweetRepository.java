package com.team_2.social_media_api.repositories;

import com.team_2.social_media_api.entities.Tweet;
import com.team_2.social_media_api.entities.User;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {
	List<Tweet> findAllByAuthorOrderByPostedDesc(User author);

	List<Tweet> findAllByInReplyToOrderByPostedDesc(Tweet tweet);

	List<Tweet> findAllByRepostOfOrderByPostedDesc(Tweet tweet);
}
