package com.example.MiniProj.service;

import com.example.MiniProj.model.Course;
import com.example.MiniProj.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    CourseRepository courseRepository;


    public List<Course>  getAllCourse() {
        return courseRepository.findAll();
    }

    public void saveCourse(Course course) {
        courseRepository.save(course);
    }

    public Course getCourseById(int id) {
        return courseRepository.findById(id).orElse(null);
    }

    public void deleteCourseById(int id) {

        courseRepository.deleteById(id);
    }

}