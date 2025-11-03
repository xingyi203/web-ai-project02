package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.PageResule;
import com.itheima.pojo.Student;
import com.itheima.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Slf4j
@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    /**
     * 增加学生
     *
     * @param student
     */
    @Override
    public void save(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.insert(student);
    }

    /**
     * 条件分页查询
     *
     * @param name
     * @param degree
     * @param clazzId
     * @param page
     * @param pageSize
     * @return
     */
    @Override
    public PageResule page(Integer name, Integer degree, Integer clazzId, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);
        List<Student> dataList = studentMapper.list(name, degree, clazzId);
        Page<Student> p = (Page<Student>) dataList;
        return new PageResule(p.getTotal(), dataList);
    }

    /**
     * 根据ID查询学生信息
     *
     * @param id
     * @return
     */
    @Override
    public Student getInfo(Integer id) {
        return studentMapper.getById(id);
    }

    /**
     * 修改学生信息
     *
     * @param student
     */
    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    /**
     * 删除学生信息
     * @param ids
     */
    @Override
    public void delete(List<Integer> ids) {
        studentMapper.delete(ids);
    }

    /**
     * 违纪处理
     * @param id
     * @param score
     */
    @Override
    public void violation(Integer id, Integer score) {
     studentMapper.updateViolation(id,score);
    }
}
