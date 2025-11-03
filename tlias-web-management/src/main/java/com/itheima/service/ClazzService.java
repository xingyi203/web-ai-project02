package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.PageResule;

import java.time.LocalDate;
import java.util.List;

public interface ClazzService {
    /**
     * 查询全部班级
     * @return
     */
    List<Clazz> findAll();

    /**
     * 新增班级
     * @param clazz
     */
    void save(Clazz clazz);

    /**
     * 条件 分页查询
     * @param name
     * @param begin
     * @param end
     * @param page
     * @param pageSize
     * @return
     */

    PageResule page(String name, LocalDate begin, LocalDate end, Integer page, Integer pageSize);

    /**
     * 根据ID查询班级
     * @param id
     * @return
     */
    Clazz getInfo(Integer id);

    /**
     * 根据ID查询班级
     * @param id
     */
    void delete(Integer id);

    /**
     * 更新班级
     * @param clazz
     */
    void update(Clazz clazz);
}
