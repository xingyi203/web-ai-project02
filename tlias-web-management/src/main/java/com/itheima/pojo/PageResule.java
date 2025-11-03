package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分解结果封装类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResule<T> {
    private Long total;
    private List<T> rows;
}
