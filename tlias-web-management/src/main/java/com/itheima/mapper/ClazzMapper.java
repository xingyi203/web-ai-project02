package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ClazzMapper {
    /**
     * 查询全部班级
     */
    @Select("select * from clazz")
    List<Clazz> findAll();

    /**
     * 新增班级
     * @param clazz
     */
    @Insert("insert into clazz VALUES (null,#{name},#{room},#{beginDate},#{endDate},#{masterId}, #{subject},#{createTime},#{updateTime})")
    void insert(Clazz clazz);

    /**
     *条件 分页查询
     * @param name
     * @param begin
     * @param end
     * @return
     */
    List<Clazz> list(String name, LocalDate begin, LocalDate end);

    /**
     * 根据ID查询班级
     * @param id
     * @return
     */
    @Select("select * from clazz where id=#{id}")
    Clazz getInfo(Integer id);

    /**
     * 根据ID查询班级 改版机下是否有学员
     * @param id
     * @return
     */
@Select("select count(*) from student where clazz_id=#{id}")
    Integer countByClazzId(Integer id);

    /**
     * 根据ID查询班级 没有学员  删除班级
     * @param id
     */
    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);

    /**
     * 更新班级
     * @param clazz
     */
    void update(Clazz clazz);




}
