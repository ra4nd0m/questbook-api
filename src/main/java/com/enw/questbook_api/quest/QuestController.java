package com.enw.questbook_api.quest;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@CrossOrigin(origins = "http://localhost:3000")
public class QuestController {
    private final QuestService service;

    public QuestController(QuestService service) {
        this.service = service;
    }

    @GetMapping("/chapters/{chapterId}/quests")
    public List<QuestResponse> getByChapter(@PathVariable Long chapterId) {
        return service.getByChapterId(chapterId);
    }

    @PostMapping("/chapters/{chapterId}/quests")
    public QuestResponse create(
            @PathVariable Long chapterId,
            @RequestBody CreateQuestRequest request) {
        return service.create(chapterId, request);
    }

    @PatchMapping("/quests/{questId}/complete")
    public QuestResponse complete(@PathVariable Long questId) {
        return service.complete(questId);
    }

    @PatchMapping("/quests/{questId}/uncomplete")
    public QuestResponse uncomplete(@PathVariable Long questId) {
        return service.uncomplete(questId);
    }
}
