package com.example.courseapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.courseapi.entity.Course;
import com.example.courseapi.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    // CREATE
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    // READ ALL
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // READ BY ID
    public Optional<Course> getCourseById(Long id) {
        return repo.findById(id);
    }

    // UPDATE
    public Course updateCourse(Long id, Course newCourse) {
        return repo.findById(id).map(course -> {
            course.setTitle(newCourse.getTitle());
            course.setDuration(newCourse.getDuration());
            course.setFee(newCourse.getFee());
            return repo.save(course);
        }).orElse(null);
    }

    // DELETE
    public boolean deleteCourse(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    // SEARCH
    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContaining(title);
    }
}