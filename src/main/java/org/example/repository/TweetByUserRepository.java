package org.example.repository;

import org.example.model.TweetByUser;
import org.example.model.TweetByUserKey;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TweetByUserRepository extends CassandraRepository<TweetByUser, TweetByUserKey> {
}
