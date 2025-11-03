package com.itheima.controller;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.JobObject;
import com.itheima.pojo.Result;
import com.itheima.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 统计员工职位数量
     *
     * @return
     */
    @GetMapping("/empJobData")
    public Result getEmpJobDate() {
        log.info("统计员工职位人数");
        JobObject jobObject = reportService.getEmpJobData();
        return Result.success(jobObject);
    }

    /**
     * 统计员工性别数量
     *
     * @return
     */
    @GetMapping("/empGenderData")
    public Result getEmpGendeerData() {
        log.info("统计员工性别数量");
        List<Map<String, Object>> genderList = reportService.getEmpGendeerData();
        return Result.success(genderList);
    }

    /**
     * 统计学生数量
     * @return
     */
    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        log.info("班级人数统计");
        ClazzCountOption clazzCountOption = reportService.getStudentCountData();
        return Result.success(clazzCountOption);
    }
    /**
     * 统计学院信息
     */
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        log.info("统计学院信息");
        List<Map> list = reportService.getStudentDegreeData();
        return Result.success(list);
    }
}
