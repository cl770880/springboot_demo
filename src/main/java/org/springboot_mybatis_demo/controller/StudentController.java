package org.springboot_mybatis_demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springboot_mybatis_demo.entry.Student;
import org.springboot_mybatis_demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author chenlong
 * @create  2026-03-29
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 查询所有学生
     */
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.list();
    }

    /**
     * 新增学生
     */
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        studentService.save(student);
        return student;
    }

    /**
     * 保存学生：有id则更新，无id则新增
     */
    @PostMapping("/save")
    public Student saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    /**
     * 删除学生
     */
    @DeleteMapping("/delete/{id}")
    public boolean deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudent(id);
    }

    /**
     * 分页查询学生
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页数量
     * @param name 姓名（模糊查询，可选）
     * @param gender 性别（可选）
     */
    @GetMapping("/page")
    public Page<Student> pageStudents(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer gender) {
        return studentService.pageStudents(pageNum, pageSize, name, gender);
    }
}
