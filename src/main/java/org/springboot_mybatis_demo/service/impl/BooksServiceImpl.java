package org.springboot_mybatis_demo.service.impl;

import org.springboot_mybatis_demo.entry.Books;
import org.springboot_mybatis_demo.mapper.BooksMapper;
import org.springboot_mybatis_demo.service.BooksService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 图书表 服务实现类
 * </p>
 *
 * @author chenlong
 * @since 2026-03-30
 */
@Service
public class BooksServiceImpl extends ServiceImpl<BooksMapper, Books> implements BooksService {

}
