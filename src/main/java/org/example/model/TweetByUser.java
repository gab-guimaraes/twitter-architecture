package org.example.model;

import java.util.UUID;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

@Table("tweets_by_user")
public class TweetByUser {

    @PrimaryKey
    private TweetByUserKey key;

    @Column("tweet_id")
    private UUID tweetId;

    @Column("user_name")
    private String userName;

    @Column("content")
    private String content;

    @Column("is_deleted")
    private Boolean deleted;

    public TweetByUserKey getKey() {
        return key;
    }

    public void setKey(TweetByUserKey key) {
        this.key = key;
    }

    public UUID getTweetId() {
        return tweetId;
    }

    public void setTweetId(UUID tweetId) {
        this.tweetId = tweetId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }
}
