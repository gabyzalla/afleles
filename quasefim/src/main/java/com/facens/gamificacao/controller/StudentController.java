package com.facens.gamificacao.controller;

import com.facens.gamificacao.dto.StudentDTO;
import com.facens.gamificacao.entity.Student;
import com.facens.gamificacao.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Operation(summary = "Lista todos os estudantes")
    @GetMapping
    public List<StudentDTO> getAll() {
        return studentService.findAll();
    }

    @Operation(summary = "Busca estudante por ID")
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getById(@PathVariable Long id) {
        return studentService.findById(id)
                .map(student -> ResponseEntity.ok(new StudentDTO(student)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Cria um estudante")
    @PostMapping
    public ResponseEntity<StudentDTO> create(@RequestBody Student student) {
        Student saved = studentService.save(student);
        return ResponseEntity.created(URI.create("/students/" + saved.getId())).body(new StudentDTO(saved));
    }

    @Operation(summary = "Processa recompensas dos estudantes")
    @PostMapping("/rewards")
    public ResponseEntity<Void> processRewards() {
        studentService.processRewards();
        return ResponseEntity.ok().build();
    }
}
