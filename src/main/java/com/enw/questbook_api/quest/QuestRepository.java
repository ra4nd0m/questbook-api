package com.enw.questbook_api.quest;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestRepository extends JpaRepository<Quest, Long> {
    List<Quest> findByChapterIdOrderByIdAsc(Long chapterId);
}