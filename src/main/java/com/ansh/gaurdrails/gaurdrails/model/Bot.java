package com.ansh.gaurdrails.gaurdrails.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bot")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Bot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String personadescription;
}
