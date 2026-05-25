package com.enw.questbook_api.quest;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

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
        if (!chapterRepository.existsById(chapterId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Chapter not found");
        }

        return questRepository.findByChapterIdOrderByIdAsc(chapterId)
                .stream()
                .map(QuestResponse::new)
                .toList();
    }

    public QuestResponse create(Long chapterId, CreateQuestRequest request) {
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chapter not found"));

        Quest quest = new Quest();
        quest.title = request.title;
        quest.description = request.description;
        quest.completed = false;
        quest.chapter = chapter;

        return new QuestResponse(questRepository.save(quest));
    }

    public QuestResponse complete(Long questId) {
        Quest quest = questRepository.findById(questId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quest not found"));

        quest.completed = true;

        return new QuestResponse(questRepository.save(quest));
    }

    public QuestResponse uncomplete(Long questId) {
        Quest quest = questRepository.findById(questId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quest not found"));

        quest.completed = false;

        return new QuestResponse(questRepository.save(quest));
    }
}
