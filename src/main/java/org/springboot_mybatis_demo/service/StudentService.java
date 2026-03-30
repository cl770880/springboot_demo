package org.springboot_mybatis_demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springboot_mybatis_demo.entry.Student;
import org.springboot_mybatis_demo.mapper.StudentMapper;
import org.springframework.stereotype.Service;

/**
 * @author chenlong
 * @create 2026-03-29-20:38
 */
@Service
public class StudentService extends ServiceImpl<StudentMapper, Student> {

    /**
     * 保存学生：有id则更新，无id则新增
     */
    public Student saveStudent(Student student) {
        saveOrUpdate(student);
        return student;
    }


    /**
     * 根据id删除学生
     * @param id 学生id
     * @return 删除成功标志boolean
     */
    public boolean deleteStudent(Long id) {
        return removeById(id);
    }

    /**
     * 分页查询
     * @param pageNum 当前页数
     * @param pageSize 页码数量
     * @param name 学生名称
     * @param gender 学生性别
     * @return list
     */
    public Page<Student> pageStudents(int pageNum, int pageSize, String name, Integer gender) {
        Page<Student> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Student> wrapper = new QueryWrapper<>();

        if (name != null && !name.isEmpty()) {
            wrapper.like("name", name);
        }
        if (gender != null) {
            wrapper.eq("gender", gender);
        }

        return page(page, wrapper);
    }
}
