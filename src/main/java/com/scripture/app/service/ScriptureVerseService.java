package com.scripture.app.service;

import com.scripture.app.dto.ScriptureVerseDto;
import com.scripture.app.entity.ScriptureVerse;
import com.scripture.app.repository.ScriptureVerseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ScriptureVerseService {

    private final ScriptureVerseRepository repository;

    public List<ScriptureVerseDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    public ScriptureVerseDto findById(Long id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new NoSuchElementException("Scripture verse not found with id: " + id));
    }

    public List<ScriptureVerseDto> findByBook(String book) {
        return repository.findByBookIgnoreCase(book).stream().map(this::toDto).toList();
    }

    public List<ScriptureVerseDto> searchByText(String keyword) {
        log.debug("Searching scripture verses with keyword: {}", keyword);
        return repository.searchByText(keyword).stream().map(this::toDto).toList();
    }

    @Transactional
    public ScriptureVerseDto create(ScriptureVerseDto dto) {
        ScriptureVerse saved = repository.save(toEntity(dto));
        log.info("Created scripture verse id={} ({} {}:{})", saved.getId(), saved.getBook(), saved.getChapter(), saved.getVerse());
        return toDto(saved);
    }

    @Transactional
    public ScriptureVerseDto update(Long id, ScriptureVerseDto dto) {
        ScriptureVerse existing = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Scripture verse not found with id: " + id));
        existing.setBook(dto.book());
        existing.setChapter(dto.chapter());
        existing.setVerse(dto.verse());
        existing.setText(dto.text());
        return toDto(repository.save(existing));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Scripture verse not found with id: " + id);
        }
        repository.deleteById(id);
        log.info("Deleted scripture verse id={}", id);
    }

    private ScriptureVerseDto toDto(ScriptureVerse v) {
        return new ScriptureVerseDto(v.getId(), v.getBook(), v.getChapter(), v.getVerse(), v.getText());
    }

    private ScriptureVerse toEntity(ScriptureVerseDto dto) {
        return ScriptureVerse.builder()
                .book(dto.book())
                .chapter(dto.chapter())
                .verse(dto.verse())
                .text(dto.text())
                .build();
    }
}