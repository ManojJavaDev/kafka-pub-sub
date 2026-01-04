package com.Kafka_pub_sub.Kafka_pub_sub.repository;


import com.Kafka_pub_sub.Kafka_pub_sub.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
}
