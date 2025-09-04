package com.practice.ms_quiz_service.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ElementCollection
    private List<Integer> questionIds;
    private String title;

    @Override
    public String toString() {
        return "Quiz [id=" + id + ", qd=" + questionIds + ", title=" + title + "]";
    }

}
