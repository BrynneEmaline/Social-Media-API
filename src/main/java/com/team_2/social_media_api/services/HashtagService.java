package com.team_2.social_media_api.services;

import com.team_2.social_media_api.dtos.HashtagDto;
import java.util.List;

public interface HashtagService {
	boolean hashtagExists(String label);
    List<HashtagDto> getAllHashtags();
}
