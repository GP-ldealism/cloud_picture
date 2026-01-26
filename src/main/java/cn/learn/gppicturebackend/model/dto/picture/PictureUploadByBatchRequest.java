package cn.learn.gppicturebackend.model.dto.picture;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName PictureuploadByBatchRequest
 * @Description TODO 批量导入请求
 * @Author HeGuoping He
 * @Date 2026/1/26
 * @Version JDK17
 */
@Data
public class PictureUploadByBatchRequest implements Serializable {

    private static final long serialVersionUID = 2789153440655942714L;
    /**
     * 搜索词
     */
    private String searchText;

    /**
     * 抓取数量
     */
    private Integer count = 10;
    /**
     * 名称前缀
     */
    private String namePrefix;

}
