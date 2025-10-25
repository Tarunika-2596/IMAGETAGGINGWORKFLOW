package com.example.imagetagging.Repositories;

import com.example.imagetagging.Entity.Image;
import com.example.imagetagging.Entity.Tag;
import com.example.imagetagging.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

@Repository
interface ImageRepository extends JpaRepository<Image, Long> {
    List<Image> findByTagsName(String tagName);
    List<Image> findByUploaderUsername(String username);
}

