package org.springboot_mybatis_demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springboot_mybatis_demo.entry.Course;

/**
 * 课程 Mapper 接口
 * @author chenlong
 * @create 2026-03-29
 */
@Mapper
public interface CourseMapper extends BaseMapper<Course> {
}
