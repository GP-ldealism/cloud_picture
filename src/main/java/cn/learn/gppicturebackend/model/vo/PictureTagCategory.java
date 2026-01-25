package cn.learn.gppicturebackend.model.vo;

import lombok.Data;

import java.util.List;

/**
 * @ClassName PictureTagCategory
 * @Description TODO
 * @Author HeGuoping He
 * @Date 2026/1/25
 * @Version JDK17
 */
@Data
public class PictureTagCategory {

    // 标签列表
    private List<String> tagList;

    // 分类列表
    private List<String> categoryList;
}
