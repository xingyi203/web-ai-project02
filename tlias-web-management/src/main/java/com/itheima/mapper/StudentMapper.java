package com.itheima.mapper;

import com.itheima.pojo.Student;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    /**
     * 增加学生
     *
     * @param student
     */

    void insert(Student student);

    /**
     * 条件分页查询
     *
     * @param name
     * @param degree
     * @param clazzId
     * @return
     */
    List<Student> list(Integer name, Integer degree, Integer clazzId);

    /**
     * 根据ID查询学生信息
     *
     * @param id
     * @return
     */
    @Select("select * from student where id=#{id}")
    Student getById(Integer id);

    /**
     * 修改学生信息
     *
     * @param student
     */
    void update(Student student);

    /**
     * 删除学生信息
     *
     * @param ids
     */
    void delete(List<Integer> ids);

    /**
     * 违纪处理
     *
     * @param id
     * @param score
     */
    @Update("update student set violation_count = violation_count + 1 , violation_score = violation_score + #{score} , update_time = now() where id = #{id}")
    void updateViolation(Integer id, Integer score);

    /**
     * 统计学生学历
     *
     * @return
     */
    @MapKey("name")
    List<Map> countStudentDegreeData();

    /**
     * 统计班级人数
     *
     * @return
     */
   // @Select("select c.name cname , count(s.id) scount from clazz c  left join student s on s.clazz_id = c.id group by c.name order by count(s.id) desc ")
    @MapKey("cname")
    List<Map<String, Object>> getStudentCount();


    /**
     * 批量插入
     */
    void insertBatch(List<Student> students);
}
