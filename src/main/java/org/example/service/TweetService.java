package org.example.service;

import java.time.Instant;
import java.util.UUID;
import org.example.model.CreateTweetRequest;
import org.example.model.Tweet;
import org.example.model.TweetByUser;
import org.example.model.TweetByUserKey;
import org.example.repository.TweetRepository;
import org.example.repository.TweetByUserRepository;
import org.springframework.stereotype.Service;

@Service
public class TweetService {

    private final TweetRepository tweetRepository;
    private final TweetByUserRepository tweetByUserRepository;

    public TweetService(TweetRepository tweetRepository, TweetByUserRepository tweetByUserRepository) {
        this.tweetRepository = tweetRepository;
        this.tweetByUserRepository = tweetByUserRepository;
    }

    public Tweet createTweet(CreateTweetRequest request) {
        Tweet tweet = new Tweet();
        tweet.setTweetId(request.getTweetId() == null ? UUID.randomUUID() : request.getTweetId());
        tweet.setUserId(request.getUserId());
        tweet.setCreatedAt(request.getCreatedAt() == null ? Instant.now() : request.getCreatedAt());
        tweet.setUserName(request.getUserName());
        tweet.setContent(request.getContent());
        tweet.setLikesCount(request.getLikesCount() == null ? 0 : request.getLikesCount());
        tweet.setDeleted(request.getDeleted() == null ? false : request.getDeleted());

        Tweet savedTweet = tweetRepository.save(tweet);
        tweetByUserRepository.save(toTweetByUser(savedTweet));

        return savedTweet;
    }

    private TweetByUser toTweetByUser(Tweet tweet) {
        TweetByUser tweetByUser = new TweetByUser();
        tweetByUser.setKey(new TweetByUserKey(tweet.getUserId(), tweet.getCreatedAt()));
        tweetByUser.setTweetId(tweet.getTweetId());
        tweetByUser.setUserName(tweet.getUserName());
        tweetByUser.setContent(tweet.getContent());
        tweetByUser.setDeleted(tweet.getDeleted());
        return tweetByUser;
    }
}
