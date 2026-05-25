package com.enw.questbook_api.quest;

import java.util.List;

import org.springframework.stereotype.Service;

import com.enw.questbook_api.chapter.Chapter;
import com.enw.questbook_api.chapter.ChapterRepository;

@Service
public class QuestService {
    private final QuestRepository questRepository;
    private final ChapterRepository chapterRepository;

    public QuestService(
            QuestRepository questRepository,
            ChapterRepository chapterRepository) {
        this.chapterRepository = chapterRepository;
        this.questRepository = questRepository;
    }

    public List<QuestResponse> getByChapterId(Long chapterId) {
        return questRepository.findByChapterIdOrderByIdAsc(chapterId)
                .stream()
                .map(QuestResponse::new)
                .toList();
    }

    public QuestResponse create(Long chapterId, CreateQuestRequest request) {
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow();

        Quest quest = new Quest();
        quest.title = request.title;
        quest.description = request.description;
        quest.completed = false;
        quest.chapter = chapter;

        return new QuestResponse(questRepository.save(quest));
    }

    public QuestResponse complete(Long questId) {
        Quest quest = questRepository.findById(questId)
                .orElseThrow();

        quest.completed = true;

        return new QuestResponse(questRepository.save(quest));
    }

    public QuestResponse uncomplete(Long questId) {
        Quest quest = questRepository.findById(questId)
                .orElseThrow();

        quest.completed = false;

        return new QuestResponse(questRepository.save(quest));
    }
}
