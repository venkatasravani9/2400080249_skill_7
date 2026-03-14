package com.example.course.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.course.entity.Course;

@Service
public class CourseService {

    List<Course> courses = new ArrayList<>();

    public Course addCourse(Course c){
        courses.add(c);
        return c;
    }

    public List<Course> getAllCourses(){
        return courses;
    }

    public Course getCourse(int id){
        for(Course c : courses){
            if(c.getCourseId()==id){
                return c;
            }
        }
        return null;
    }

    public Course updateCourse(int id,Course newCourse){

        Course c = getCourse(id);

        if(c!=null){
            c.setTitle(newCourse.getTitle());
            c.setDuration(newCourse.getDuration());
            c.setFee(newCourse.getFee());
        }

        return c;
    }

    public boolean deleteCourse(int id){
        return courses.removeIf(c->c.getCourseId()==id);
    }

    public List<Course> searchByTitle(String title){

        List<Course> result = new ArrayList<>();

        for(Course c : courses){
            if(c.getTitle().equalsIgnoreCase(title)){
                result.add(c);
            }
        }

        return result;
    }
}