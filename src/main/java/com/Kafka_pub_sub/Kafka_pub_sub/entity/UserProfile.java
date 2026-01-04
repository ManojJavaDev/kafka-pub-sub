package com.Kafka_pub_sub.Kafka_pub_sub.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "user_profile")
public class UserProfile {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL best practice
        private Long id;

        @Column(nullable = false)
        private String name;

        @Column(nullable = false, unique = true)
        private String email;

        @Column
        private String phone;

        public UserProfile(Long id, String name, String email, String phone) {
                this.id = id;
                this.name = name;
                this.email = email;
                this.phone = phone;
        }

        public UserProfile() {
        }
// getters & setters


        public Long getId() {
                return id;
        }

        public String getName() {
                return name;
        }

        public String getEmail() {
                return email;
        }

        public String getPhone() {
                return phone;
        }

        public void setName(String name) {
                this.name = name;
        }

        public void setEmail(String email) {
                this.email = email;
        }

        public void setPhone(String phone) {
                this.phone = phone;
        }
}

