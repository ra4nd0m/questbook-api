package com.enw.questbook_api.chapter;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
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
    public Chapter create(@RequestBody Chapter chapter) {
        return service.create(chapter);
    }
}