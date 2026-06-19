package com.doconnectai.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "questions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    
    @OneToMany(mappedBy = "question",
            cascade = CascadeType.ALL)
    private java.util.List<Answer> answers;

    @Column(length = 5000)
    private String description;

    private String tags;

    private LocalDateTime createdAt;
}