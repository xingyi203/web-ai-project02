package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

/**
 * 查询所有的部门数据
 */
public interface DeptService {
    List<Dept> findAll();

    /**
     * 根据Id删除部门
     *
     * @param id
     */
    void deleteById(Integer id);

    /**
     * 新增部门
     *
     * @param dept
     */
    void add(Dept dept);

    /**
     * 部门id查询
     *
     * @param id
     * @return
     */
    Dept getById(Integer id);

    /**
     * 修改部门
     *
     * @param dept
     */
    void update(Dept dept);
}
