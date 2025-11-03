package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResule;

import java.util.List;

public interface EmpService {
    /**
     * 分页查询
     *
     * @param page     页码
     * @param pageSize 记录数
     * @return
     */
  /*  PageResule<Emp> page(Integer page, Integer pageSize, String name,
                         Integer gender,
                         LocalDate begin,
                         LocalDate end);*/
    PageResule<Emp> page(EmpQueryParam empQueryParam);

    /**
     * 新增员工信息
     *
     * @param emp
     */
    void save(Emp emp) throws Exception;

    /**
     * 批量删除员工
     *
     * @param ids
     */

    void delete(List<Integer> ids);

    /**
     * 删除-查询回显
     *
     * @param id
     * @return
     */
    Emp getInfo(Integer id);

    /**
     * 修改员工
     *
     * @param emp
     */
    void update(Emp emp);

    /**
     * 查询所有员工
     * @return
     */
    List<Emp> list();

    /**
     * 登陆方法
     * @param emp
     * @return
     */
    LoginInfo login(Emp emp);
}
