package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    /**
     * 查询所有部门数据
     *
     * @return
     */


    /**
     * 方式1 手动结果映射
     * @return
     */
 /*   @Results({
            @Result(column = "create_time", property = "createTime"),
            @Result(column = "update_time", property = "updateTime")
    })*/

    /**
     * 方式2 起别名
     *
     * @return
     */
    //  @Select("select id, name, create_time  createTime, update_time updateTime from dept order by update_time desc ;")
    @Select("select id, name, create_time  , update_time  from dept order by update_time desc ;")
/**
 * 查找
 */
    List<Dept> findAll();

    /**
     * 删除
     *
     * @param id
     */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    /**
     * 新增
     *
     * @param dept
     */
    @Insert("insert into dept(name, create_time, update_time)values (#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);

    /**
     * id查询部门数据
     *
     * @param id
     * @return
     */
    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    Dept getById(Integer id);

    /**
     * 更新部门
     *
     * @param dept
     */
    @Update("update dept set name =#{name} ,update_time=#{updateTime} where id = #{id};")
    void update(Dept dept);
}
