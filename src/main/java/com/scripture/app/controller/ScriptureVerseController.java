package com.scripture.app.controller;

import com.scripture.app.dto.ScriptureVerseDto;
import com.scripture.app.service.ScriptureVerseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/v1/scriptures")
@RequiredArgsConstructor
public class ScriptureVerseController {

    private final ScriptureVerseService service;

    @GetMapping
    public List<ScriptureVerseDto> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ScriptureVerseDto getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/book/{book}")
    public List<ScriptureVerseDto> getByBook(@PathVariable String book) {
        return service.findByBook(book);
    }

    @GetMapping("/search")
    public List<ScriptureVerseDto> search(@RequestParam String keyword) {
        return service.searchByText(keyword);
    }

    @PostMapping
    public ResponseEntity<ScriptureVerseDto> create(@Valid @RequestBody ScriptureVerseDto dto) {
        ScriptureVerseDto created = service.create(dto);
        URI location = URI.create("/api/v1/scriptures/" + created.id());
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ScriptureVerseDto update(@PathVariable Long id, @Valid @RequestBody ScriptureVerseDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ProblemDetail> handleNotFound(NoSuchElementException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Scripture Verse Not Found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem);
    }
}
