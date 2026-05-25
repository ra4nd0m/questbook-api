package com.enw.questbook_api.quest;

public class QuestResponse {
    public Long id;
    public String title;
    public String description;
    public boolean completed;

    public QuestResponse(Quest quest) {
        this.id = quest.id;
        this.title = quest.title;
        this.description = quest.description;
        this.completed = quest.completed;
    }
}
