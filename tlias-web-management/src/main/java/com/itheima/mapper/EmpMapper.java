package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 员工信息
 */
@Mapper
public interface EmpMapper {

    // ---------------------------------- 原始分页查询实现 -------------------
    /**
     * 查询总记录数
     */
    //@Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    //public Long count();

    /**
     * 分页查询
     */
    //@Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id " +
    //        "order by e.update_time desc limit #{start},#{pageSize}")
    //public List<Emp> list(Integer start, Integer pageSize);


    //@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")
   /* public List<Emp> list( String name,
                           Integer gender,
                           LocalDate begin,
                           LocalDate end);*/

    /**
     * 条件查询员工信息
     *
     * @param empQueryParam
     * @return
     */

    public List<Emp> list(EmpQueryParam empQueryParam);

    /**
     * 新增员工
     *
     * @param emp
     */


    @Options(useGeneratedKeys = true, keyProperty = "id")//获取到生成的主键
    @Insert("insert into  emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)\n" +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    /**
     * 根据id批量删除员工的基本信息
     *
     * @param ids
     */
    void deleteById(List<Integer> ids);

    /**
     * 删除-查询回显
     *
     * @param id
     * @return
     */
    Emp getById(Integer id);

    /**
     * 更新员工基本信息
     *
     * @param emp
     */
    void updateById(Emp emp);


    /**
     * 导入员工信息
     *
     * @return
     */

    @MapKey("pos")
    List<Map<String, Object>> conutEmpJobData();

    /**
     * 统计员工性别数量
     *
     * @return
     */
    @MapKey("name")
    List<Map<String, Object>> conutEmpGenderData();

    /**
     * 查询所有员工
     * @return
     */
    @Select("select id, username, password, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time from emp")
    List<Emp> findAll();

    /**
     * id查询员工人数
     */
    @Select("select count(*) from emp where dept_id = #{deptId}")
    Integer countByDeptId(Integer deptId);

    /**
     * 登陆方法
     * @param emp
     * @return
     */
    @Select("select id, username,name  from emp where username = #{username} and password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
