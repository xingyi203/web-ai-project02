package com.itheima.service;

import com.itheima.controller.ClazzController;
import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.JobObject;

import java.util.List;
import java.util.Map;

/**
 * 统计员工职位数量
 */
public interface ReportService {
    JobObject getEmpJobData();

    /**
     * 统计员工性别数量
     *
     * @return
     */
    List<Map<String, Object>> getEmpGendeerData();

    /**
     * 统计学生数量
     * @return
     */

    ClazzCountOption getStudentCountData();

    /**
     * 统计学院信息
     * @return
     */
    List<Map> getStudentDegreeData();
}
