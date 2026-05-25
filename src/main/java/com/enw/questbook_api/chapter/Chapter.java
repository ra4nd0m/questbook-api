package com.enw.questbook_api.chapter;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotBlank
    public String title;

    public String description;

    public int sortOrder;
}
