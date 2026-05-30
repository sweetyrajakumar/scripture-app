package com.scripture.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "scripture_verses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScriptureVerse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String book;

    private Integer chapter;

    private Integer verse;

    @Column(columnDefinition = "TEXT")
    private String text;
}