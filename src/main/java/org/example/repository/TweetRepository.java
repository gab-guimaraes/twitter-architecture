package org.example.repository;

import java.util.UUID;
import org.example.model.Tweet;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TweetRepository extends CassandraRepository<Tweet, UUID> {
}
