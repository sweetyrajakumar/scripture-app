package com.scripture.app.repository;

import com.scripture.app.entity.ScriptureVerse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScriptureVerseRepository extends JpaRepository<ScriptureVerse, Long> {

    List<ScriptureVerse> findByBookIgnoreCase(String book);

    List<ScriptureVerse> findByBookIgnoreCaseAndChapter(String book, Integer chapter);

    @Query("SELECT s FROM ScriptureVerse s WHERE LOWER(s.text) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<ScriptureVerse> searchByText(@Param("keyword") String keyword);
}