package com.Kafka_pub_sub.Kafka_pub_sub.service;


import com.Kafka_pub_sub.Kafka_pub_sub.entity.UserProfile;

import java.util.List;


public interface UserProfileService {

    List<UserProfile> getAllUserProfiles();

    String addUserProfile(UserProfile userProfile);

    String deleteUserProfile(Long Id);



    String updateUserProfile(UserProfile userProfile);
}




