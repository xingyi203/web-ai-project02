package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResule;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 员工管理Controller
 */
@RequestMapping("/emps")
@RestController
@Slf4j
public class EmpController {

    @Autowired
    private EmpService empService;

    /**
     * 分页查询
     *
     * @return
     */
 /*   @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name,
                       Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
       *//* if (page == null) {
            page = 1;
        }*//*
        log.info("分页查询{} ,{},{},{},{},{}", page, pageSize,name,gender,begin,end);
        PageResule<Emp> pageResule = empService.page(page, pageSize,name,gender,begin,end);
        return Result.success(pageResule);
    }*/

    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
       /* if (page == null) {
            page = 1;
        }*/
        log.info("分页查询{} ", empQueryParam);
        PageResule<Emp> pageResule = empService.page(empQueryParam);
        return Result.success(pageResule);
    }

    /**
     * 新增员工
     *
     * @return
     */
    @PostMapping
    public Result save(@RequestBody Emp emp) throws Exception {
        log.info("新增员员工:{}", emp);
        empService.save(emp);
        return Result.success();
    }

    /**
     * 删除员工
     *
     * @return
     */
 /*   @DeleteMapping
    public Result delete(Integer[] ids) {
        log.info("删除员工：{}", Arrays.toString(ids));
        return Result.success();
    }*/

    /**
     * List集合
     *
     * @param ids
     * @return
     */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /**
     * 删除-查询回显
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("删除-查询回显:{}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /**
     * 修改员工
     *
     * @return
     */
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工：{}", emp);
        empService.update(emp);
        return Result.success();
    }

    /**
     * 查询所有员工
     */
    @GetMapping("/list")
    public Result list() {
        log.info("查询所有员工");
        List<Emp> list = empService.list();
        return Result.success(list);
    }

}
