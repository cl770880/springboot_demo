package org.springboot_mybatis_demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springboot_mybatis_demo.entry.Course;
import org.springboot_mybatis_demo.mapper.CourseMapper;
import org.springframework.stereotype.Service;

/**
 * 课程 Service
 * @author chenlong
 * @create 2026-03-29
 */
@Service
public class CourseService extends ServiceImpl<CourseMapper, Course> {

    /**
     * 保存课程：有id则更新，无id则新增
     */
    public Course saveCourse(Course course) {
        saveOrUpdate(course);
        return course;
    }

    /**
     * 删除课程
     */
    public boolean deleteCourse(Long id) {
        return removeById(id);
    }

    /**
     * 分页查询课程
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param name 课程名称（模糊查询）
     * @param teacher 授课老师（模糊查询）
     */
    public Page<Course> pageCourses(int pageNum, int pageSize, String name, String teacher) {
        Page<Course> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Course> wrapper = new QueryWrapper<>();

        if (name != null && !name.isEmpty()) {
            wrapper.like("name", name);
        }
        if (teacher != null && !teacher.isEmpty()) {
            wrapper.like("teacher", teacher);
        }

        return page(page, wrapper);
    }
}
