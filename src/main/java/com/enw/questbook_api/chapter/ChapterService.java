package com.enw.questbook_api.chapter;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChapterService {
    private final ChapterRepository repository;

    public ChapterService(ChapterRepository repository) {
        this.repository = repository;
    }

    public List<Chapter> getAll() {
        return repository.findAllByOrderBySortOrderAsc();
    }

    public Chapter create(Chapter chapter) {
        return repository.save(chapter);
    }
}