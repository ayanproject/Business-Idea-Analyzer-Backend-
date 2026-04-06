package Schmooze.Media.New.Idea.Analyzer.repository;

import Schmooze.Media.New.Idea.Analyzer.model.IdeaReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdeaRepository extends JpaRepository<IdeaReport, Long> {
}