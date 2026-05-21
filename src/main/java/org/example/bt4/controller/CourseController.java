package org.example.bt4.controller;

import lombok.RequiredArgsConstructor;
import org.example.bt4.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/{id}")
    public String getCourse(@PathVariable Long id) {

        return courseService.getCourseById(id);
    }
}