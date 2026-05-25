package com.enw.questbook_api.chapter;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/chapters")
public class ChapterController {
    private final ChapterService service;

    public ChapterController(ChapterService service) {
        this.service = service;
    }

    @GetMapping
    public List<Chapter> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Chapter create(@Valid @RequestBody Chapter chapter) {
        return service.create(chapter);
    }
}
