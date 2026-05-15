package org.example.controller;

import org.example.model.CreateTweetRequest;
import org.example.model.Tweet;
import org.example.service.TweetService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TweetController {

    private final TweetService tweetService;

    public TweetController(TweetService tweetService) {
        this.tweetService = tweetService;
    }

    @PostMapping("/createTweet")
    @ResponseStatus(HttpStatus.CREATED)
    public Tweet createTweet(@RequestBody CreateTweetRequest request) {
        return tweetService.createTweet(request);
    }
}
