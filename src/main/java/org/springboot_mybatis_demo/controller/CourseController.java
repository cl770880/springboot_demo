package org.springboot_mybatis_demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springboot_mybatis_demo.entry.Course;
import org.springboot_mybatis_demo.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 课程 Controller
 * @author chenlong
 * @create 2026-03-29
 */
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    /**
     * 查询所有课程
     */
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.list();
    }

    /**
     * 根据ID查询课程
     */
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getById(id);
    }

    /**
     * 新增课程
     */
    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        courseService.save(course);
        return course;
    }

    /**
     * 保存课程：有id则更新，无id则新增
     */
    @PostMapping("/save")
    public Course saveCourse(@RequestBody Course course) {
        return courseService.saveCourse(course);
    }

    /**
     * 删除课程
     */
    @DeleteMapping("/delete/{id}")
    public boolean deleteCourse(@PathVariable Long id) {
        return courseService.deleteCourse(id);
    }

    /**
     * 分页查询课程
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页数量
     * @param name 课程名称（模糊查询，可选）
     * @param teacher 授课老师（模糊查询，可选）
     */
    @GetMapping("/page")
    public Page<Course> pageCourses(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String teacher) {
        return courseService.pageCourses(pageNum, pageSize, name, teacher);
    }
}
