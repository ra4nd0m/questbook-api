package com.enw.questbook_api.quest;

import jakarta.validation.constraints.NotBlank;

public class CreateQuestRequest {
    @NotBlank
    public String title;
    public String description;
}
