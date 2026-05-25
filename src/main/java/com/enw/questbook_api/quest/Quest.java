package com.enw.questbook_api.quest;

import com.enw.questbook_api.chapter.Chapter;

import jakarta.persistence.*;

@Entity
public class Quest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String title;

    public String description;

    public boolean completed;

    @ManyToOne
    @JoinColumn(name = "chapter_id")
    public Chapter chapter;
}