package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.JobObject;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    /**
     * 统计员工职位数量
     *
     * @return
     */
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobObject getEmpJobData() {
        //1.调用empMapper接口 获取统计数据
        List<Map<String, Object>> list = empMapper.conutEmpJobData();///key:pos value:num

        //2.组装结果并返回
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();

        return new JobObject(jobList, dataList);

    }

    /**
     * 统计员工性别数量
     *
     * @return
     */
    @Override
    public List<Map<String, Object>> getEmpGendeerData() {
        return empMapper.conutEmpGenderData();
    }


    /**
     * 统计学员信息
     *
     * @return
     */
    @Override
    public List<Map> getStudentDegreeData() {
        return studentMapper.countStudentDegreeData();
    }

    /**
     * 统计学生数量
     *
     * @return
     */
    @Override
    public ClazzCountOption getStudentCountData() {
        List<Map<String, Object>> countList = studentMapper.getStudentCount();

        if (!CollectionUtils.isEmpty(countList)) {
            List<Object> clazzList = countList.stream().map(map -> {
                return map.get("cname");
            }).toList();

            List<Object> dataList = countList.stream().map(map -> {
                return map.get("scount");
            }).toList();

            return new ClazzCountOption(clazzList, dataList);
        }
        //  return new ClazzCountOption(Collections.emptyList(), Collections.emptyList());  // 返回空集合

        return null;

    }
}




