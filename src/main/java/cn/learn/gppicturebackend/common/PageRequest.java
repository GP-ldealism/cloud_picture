package cn.learn.gppicturebackend.common;

import lombok.*;

/**
 * @ClassName PageRequest
 * @Description 通用分页请求类
 * @Author He Guoping
 * @Date 2026/1/1 11:49
 * @Version JDK17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageRequest {
    /**
     * 当前页号
     */
    private int current = 1;
    /**
     * 页面大小
     */
    private int pageSize = 10;
    /**
     * 排序字段
     */
    private String sortField;
    /**
     * 排序顺序
     */
    private String sortOrder = "descend";
}
