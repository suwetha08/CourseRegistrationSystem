package com.example.MiniProj.controller;

import com.example.MiniProj.model.Course;
import com.example.MiniProj.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Coursecontroller {
    @Autowired
    CourseService courseService;

    @GetMapping("/")
    public String viewHomePage(Model model){

        model.addAttribute("ListCourse",courseService.getAllCourse());
        return "index";

    }
    @GetMapping("/showNewCourseForm")
    public String showNewCourseForm(Model model){
        model.addAttribute("course",new Course());
        return "new_course";
    }
    @PostMapping("/saveCourse")
    public String saveCourse(@ModelAttribute("course") Course course){
        courseService.saveCourse(course);
        return "redirect:/";
    }
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") int id, Model model) {
        Course course = courseService.getCourseById(id);
        model.addAttribute("course", course);
        return "update_course";
    }

    @PostMapping("/updateCourse")
    public String updateCourse(@ModelAttribute("course") Course course) {
        courseService.saveCourse(course);
        return "redirect:/";
    }

    @GetMapping("/deleteCourse/{id}")
    public String deleteCourse(@PathVariable("id") int id) {
        courseService.deleteCourseById(id);
        return "redirect:/";
    }



}