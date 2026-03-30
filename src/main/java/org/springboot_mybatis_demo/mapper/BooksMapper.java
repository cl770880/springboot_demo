package org.springboot_mybatis_demo.mapper;

import org.springboot_mybatis_demo.entry.Books;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 图书表 Mapper 接口
 * </p>
 *
 * @author chenlong
 * @since 2026-03-30
 */
@Mapper
public interface BooksMapper extends BaseMapper<Books> {

}

