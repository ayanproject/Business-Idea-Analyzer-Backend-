package Schmooze.Media.New.Idea.Analyzer.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "idea_reports")
public class IdeaReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String originalIdea;

    @Column(columnDefinition = "TEXT")
    private String problemSummary;

    @Column(columnDefinition = "TEXT")
    private String targetCustomer;

    @Column(columnDefinition = "TEXT")
    private String marketAnalysis;

    private String riskLevel;

    private int profitabilityScore;

    @Column(columnDefinition = "TEXT")
    private String competitors;

    @Column(columnDefinition = "TEXT")
    private String techStack;

    private LocalDateTime createdAt = LocalDateTime.now();
}