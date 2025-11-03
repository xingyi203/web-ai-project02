package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;

    /**
     * 原始分页代码
     * @param page 页码
     * @param pageSize 记录数
     * @return
     */
   /* @Override
    public PageResule<Emp> page(Integer page, Integer pageSize) {
        //1.调用Mapper查询总记录数
        Long total = empMapper.count();
        //2.调用Mapper接口 查询列表结果
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.list(start, pageSize);
        //3.封装结果 PageResult
        return new PageResule<Emp>(total,rows);
    }*/

    /**
     * PageHelper分页擦汗寻
     *
     * @param page     页码
     * @param pageSize 记录数
     * @return
     */
/*    @Override
    public PageResule<Emp> page(Integer page, Integer pageSize, String name,
                                Integer gender,
                                LocalDate begin,
                                LocalDate end) {
        //1.设置分页参数（PageHelper）
        PageHelper.startPage(page, pageSize);
        //2.执行查询
        List<Emp> emlist = empMapper.list(name, gender, begin, end);
        //3.解析查询结果，并封装

        Page<Emp> p = (Page<Emp>) emlist;
        return new PageResule<Emp>(p.getTotal(), p.getResult());
    }*/
    @Override
    public PageResule<Emp> page(EmpQueryParam empQueryParam) {
        //1.设置分页参数（PageHelper）
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        //2.执行查询
        List<Emp> emlist = empMapper.list(empQueryParam);
        //3.解析查询结果，并封装

        Page<Emp> p = (Page<Emp>) emlist;
        return new PageResule<Emp>(p.getTotal(), p.getResult());
    }

    /**
     * 新增员工
     *
     * @param emp
     */
    @Transactional(rollbackFor = {Exception.class})//开始事务 提交事务 回滚事务
    //默认出现运行时异常才会回滚
    @Override
    public void save(Emp emp) throws Exception {


        try {
            //1.保存员工基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            //2.保存员工工作经历
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)) {
                //遍历集合，为empId赋值
                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工:" + emp);
            empLogService.insertLog(empLog);
        }


    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        //删除基本信息
        empMapper.deleteById(ids);
        //删除员工工作经历信息
        empExprMapper.deleyeByEmpIds(ids);
    }

    /**
     * 删除-查询回显
     *
     * @param id
     * @return
     */
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    /**
     * 修改员工
     *
     * @param emp
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        //1.需要根据ID修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //2.修改员工工作经历
        //2.1先根据员工的ID删除原有的工作经历
        empExprMapper.deleyeByEmpIds(Arrays.asList(emp.getId()));

        //2.2在增加员工新的工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);

        }

    }

    /**
     * 查询所有员工
     *
     * @return
     */
    @Override
    public List<Emp> list() {
        return empMapper.findAll();
    }

    /**
     * 登陆方法
     *
     * @param emp
     * @return
     */
    @Override
    public LoginInfo login(Emp emp) {
        //调用mapper  查询员工信息
        Emp e = empMapper.selectByUsernameAndPassword(emp);

        //判断是否存在员工
        //存在 组装登录成功信息
        if (e != null) {
            log.info("登录成功：{}", e);
            //生成jwt令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String jwt= JwtUtils.generateToken(claims);

            return new LoginInfo(e.getUsername(), e.getName(), jwt, e.getId());
        }

        //不存在 返回null
        return null;
    }
}
