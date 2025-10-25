package com.example.imagetagging.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Image {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String filename;
    private LocalDateTime uploadDate;

    @ManyToOne
    private User uploader;

    @ManyToMany
    private Set<Tag> tags = new HashSet<>();
}
