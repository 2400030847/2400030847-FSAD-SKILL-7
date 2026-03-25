package com.example.courseapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.courseapi.entity.Course;
import com.example.courseapi.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

	@Autowired
	private CourseService service;

	@PostMapping
	public ResponseEntity<Course> addCourse(@RequestBody Course course) {
		Course c = service.addCourse(course);
		return new ResponseEntity<>(c, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<Course>> getCourses() {
		return new ResponseEntity<>(service.getAllCourses(), HttpStatus.OK);
	}

	@PutMapping
	public ResponseEntity<Course> updateCourse(@RequestBody Course course) {
		Course c = service.updateCourse(course);
		return new ResponseEntity<>(c, HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable int id) {
		service.deleteCourse(id);
		return new ResponseEntity<>("Course Deleted Successfully", HttpStatus.OK);
	}

	@GetMapping("/search/{title}")
	public ResponseEntity<List<Course>> searchCourse(@PathVariable String title) {
		return new ResponseEntity<>(service.searchCourse(title), HttpStatus.OK);
	}

}