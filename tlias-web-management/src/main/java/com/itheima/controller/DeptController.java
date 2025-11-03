package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j //日志输出
@RequestMapping("/depts")
@RestController
public class DeptController {

    //private static final Logger log= LoggerFactory.getLogger(DeptController.class);


    @Autowired
    private DeptService deptService;

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)

    /**
     * 查询部门
     *
     * @return
     */

    @GetMapping
    public Result list() {
        //   System.out.println("查询全部部门数据");
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    /**
     * 删除部门 方式1：HttpServletRequest
     */
    /*@DeleteMapping("/depts")
    public Result delete(HttpServletRequest request) {
        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);
        System.out.println("id删除部门数据" + id);
        return Result.success();*/

    /**
     * 方式2：@RequestParm
     */
 /*   @DeleteMapping("depts")
    public Result delete(@RequestParam(value = "id", required = false) Integer deptid) {
        System.out.println("根据ID删除部门" + deptid);
        return Result.success();
    }*/

    /**
     * 方式3：省略@RequestParm 前端方法名与服务器端一致
     */
    @DeleteMapping
    public Result delete(Integer id) {
        //System.out.println("根部ID删除部门" + id);
        log.info("根部ID删除部门:{}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    /**
     * 新增  @RequestBody  json格式
     */
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        //System.out.println("新增部门" + dept);
        log.info("新增部门 {}", dept);
        deptService.add(dept);
        return Result.success();
    }

    /**
     * 修改查询
     */
/*    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable("id") Integer deptid) {
        System.out.println("id查询部门" + deptid);
        return Result.success();
    }*/
    @GetMapping("{id}")
    public Result getInfo(@PathVariable Integer id) {
        //  System.out.println("修改查询id：" + id);
        log.info("修改查询id {}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }


    /**
     * 修改部门
     */
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        // System.out.println("修改部门" + dept);
        log.info("修改部门 {}", dept);
        deptService.update(dept);
        return Result.success();
    }
}

