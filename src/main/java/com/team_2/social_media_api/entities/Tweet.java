package com.team_2.social_media_api.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.sql.Timestamp;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Tweet {

    @Id
    @GeneratedValue
    private Long id;

    private Integer author;

    @CreationTimestamp
    private Timestamp posted;

    private boolean deleted;

    private String content;

    private Integer inReplyTo;

    private Integer repostOf;
}
