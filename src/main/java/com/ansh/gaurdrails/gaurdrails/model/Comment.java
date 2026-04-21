package com.ansh.gaurdrails.gaurdrails.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long post_id;
    private Long author_id;

    @Column(columnDefinition = "TEXT")
    private String content;

//    @Max(20)
    private int depthLevel;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
